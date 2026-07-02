package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.CheckoutRequestDTO;
import com.hoangbao.restaurant_backend.dto.InvoiceResponseDTO;
import com.hoangbao.restaurant_backend.entity.*;
import com.hoangbao.restaurant_backend.enums.*;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.*;
import com.hoangbao.restaurant_backend.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private final OrderRepository orderRepository;
    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;
    private final RestaurantTableRepository tableRepository;
    private final CustomerVoucherRepository customerVoucherRepository;
    private final PointHistoryRepository pointHistoryRepository;
    private final VoucherRepository voucherRepository;
    private final CustomerProfileRepository customerProfileRepository;

    @Autowired
    public InvoiceServiceImpl(OrderRepository orderRepository, InvoiceRepository invoiceRepository,
            PaymentRepository paymentRepository, RestaurantTableRepository tableRepository,
            CustomerVoucherRepository customerVoucherRepository, PointHistoryRepository pointHistoryRepository,
            VoucherRepository voucherRepository, CustomerProfileRepository customerProfileRepository) {
        this.orderRepository = orderRepository;
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
        this.tableRepository = tableRepository;
        this.customerVoucherRepository = customerVoucherRepository;
        this.pointHistoryRepository = pointHistoryRepository;
        this.voucherRepository = voucherRepository;
        this.customerProfileRepository = customerProfileRepository;
    }

    @Override
    @Transactional
    public InvoiceResponseDTO checkoutOrder(CheckoutRequestDTO request) {
        // 1. Tìm Order và kiểm tra
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + request.getOrderId()));

        if (order.getInvoice() != null) {
            throw new IllegalStateException("Order has already been checked out.");
        }

        // 2. Tính toán các giá trị
        BigDecimal subTotal = order.getOrderDetails().stream()
                .map(detail -> detail.getPriceAtTime().multiply(new BigDecimal(detail.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal surchargeAmount = BigDecimal.ZERO;
        if (order.getTable() != null && order.getTable().getArea().getSurchargePercent() != null) {
            BigDecimal surchargePercent = order.getTable().getArea().getSurchargePercent();
            surchargeAmount = subTotal.multiply(surchargePercent.divide(new BigDecimal(100)));
        }

        BigDecimal discountAmount = BigDecimal.ZERO;
        CustomerVoucher customerVoucher = null;
        if (request.getCustomerVoucherId() != null) {
            customerVoucher = customerVoucherRepository.findById(request.getCustomerVoucherId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "CustomerVoucher not found with id: " + request.getCustomerVoucherId()));

            if (customerVoucher.getStatus() != CustomerVoucherStatus.unused) {
                throw new IllegalStateException("Voucher is already used or expired.");
            }

            Voucher voucher = customerVoucher.getVoucher();

            if (voucher.getMinOrderValue() != null && subTotal.compareTo(voucher.getMinOrderValue()) < 0) {
                throw new IllegalStateException("Đơn hàng chưa đạt giá trị tối thiểu để sử dụng voucher.");
            }

            switch (voucher.getDiscountType()) {
                case fixed_amount:
                    discountAmount = voucher.getDiscountValue();
                    break;
                case percentage:
                    discountAmount = subTotal.multiply(
                            voucher.getDiscountValue().divide(new BigDecimal(100), 2, RoundingMode.HALF_UP));
                    break;
            }
            // Mark voucher as used
            customerVoucher.setStatus(CustomerVoucherStatus.used);
            customerVoucher.setUsedAt(LocalDateTime.now());
            voucher.setUsedCount(voucher.getUsedCount() + 1);
            voucherRepository.save(voucher); // <-- Sửa lỗi: Lưu lại voucher gốc
            customerVoucherRepository.save(customerVoucher);
        }

        BigDecimal finalTotal = subTotal.add(surchargeAmount).subtract(discountAmount);

        // 3. Khởi tạo và lưu Invoice
        Invoice invoice = new Invoice();
        invoice.setOrder(order);
        invoice.setSubTotal(subTotal);
        invoice.setCustomerVoucher(customerVoucher);
        invoice.setSurchargeAmount(surchargeAmount);
        invoice.setDiscountAmount(discountAmount);
        invoice.setFinalTotal(finalTotal);
        invoice.setPaymentStatus(PaymentStatus.fully_paid);

        Invoice savedInvoice = invoiceRepository.save(invoice);

        // Cập nhật invoice_id cho tất cả order details
        if (order.getOrderDetails() != null) {
            order.getOrderDetails().forEach(detail -> detail.setInvoice(savedInvoice));
            orderRepository.save(order);
        }

        // 4. Khởi tạo và lưu Payment
        Payment payment = new Payment();
        payment.setInvoice(savedInvoice);
        payment.setAmount(finalTotal);
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentType(PaymentType.final_payment);

        paymentRepository.save(payment);

        // 5. Cập nhật trạng thái Order
        order.setStatus(OrderStatus.completed);
        orderRepository.save(order);

        // 6. Cập nhật trạng thái Bàn (nếu có)
        if (order.getTable() != null) {
            RestaurantTable table = order.getTable();
            table.setStatus(TableStatus.available);
            tableRepository.save(table);
        }

        // 7. Cộng điểm cho khách hàng (nếu có)
        if (order.getCustomerAccount() != null) {
            CustomerProfile customer = order.getCustomerAccount();
            // Ví dụ: 10,000 VND = 1 điểm
            int pointsEarned = finalTotal.divide(new BigDecimal("10000"), 0, BigDecimal.ROUND_DOWN).intValue();
            customer.setLoyaltyPoints(customer.getLoyaltyPoints() + pointsEarned);
            customerProfileRepository.save(customer); // Sửa lỗi: Lưu lại thông tin điểm thưởng của khách hàng

            PointHistory pointHistory = new PointHistory();
            pointHistory.setAccount(customer);
            pointHistory.setOrder(order);
            pointHistory.setPointsChanged(pointsEarned);
            pointHistory.setActionType(PointActionType.earn);
            pointHistory.setDescription("Tích điểm từ hóa đơn #" + savedInvoice.getInvoiceId());
            pointHistoryRepository.save(pointHistory);
        }

        // Thay vì map trực tiếp, gọi lại getById để tận dụng query đã được tối ưu
        // và đảm bảo tất cả các trường (bao gồm cả paymentMethod) được điền chính xác.
        return getById(savedInvoice.getInvoiceId());
    }

    @Override
    @Transactional(readOnly = true)
    public List<InvoiceResponseDTO> getAll() {
        return invoiceRepository.findAllWithPayments().stream()
                .map(invoice -> mapToInvoiceResponseDTO(invoice, null)) // PaymentMethod can be null for GET
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public InvoiceResponseDTO getById(Integer id) {
        Invoice invoice = invoiceRepository.findByIdWithPayments(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id: " + id));
        return mapToInvoiceResponseDTO(invoice, null); // PaymentMethod can be null for GET
    }

    private InvoiceResponseDTO mapToInvoiceResponseDTO(Invoice invoice,
            com.hoangbao.restaurant_backend.enums.PaymentMethod paymentMethod) {
        InvoiceResponseDTO dto = new InvoiceResponseDTO();
        dto.setInvoiceId(invoice.getInvoiceId());
        dto.setOrderId(invoice.getOrder().getOrderId());
        dto.setSubTotal(invoice.getSubTotal());
        dto.setSurchargeAmount(invoice.getSurchargeAmount());
        dto.setDiscountAmount(invoice.getDiscountAmount());
        dto.setFinalTotal(invoice.getFinalTotal());
        dto.setPaymentStatus(invoice.getPaymentStatus());
        dto.setCreatedAt(invoice.getCreatedAt());
        if (paymentMethod != null) {
            dto.setPaymentMethod(paymentMethod.name());
        } else if (invoice.getPayments() != null && !invoice.getPayments().isEmpty()) {
            // Lấy phương thức thanh toán từ payment gần nhất nếu có
            dto.setPaymentMethod(invoice.getPayments().get(0).getPaymentMethod().name());
        }
        return dto;
    }
}