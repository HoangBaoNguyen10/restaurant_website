package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.CreateOrderRequestDTO;
import com.hoangbao.restaurant_backend.dto.OrderResponseDTO;
import com.hoangbao.restaurant_backend.entity.*;
import com.hoangbao.restaurant_backend.enums.OrderDetailServedStatus;
import com.hoangbao.restaurant_backend.enums.OrderStatus;
import com.hoangbao.restaurant_backend.enums.TableStatus;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.*;
import com.hoangbao.restaurant_backend.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final RestaurantTableRepository tableRepository;
    private final CustomerProfileRepository customerProfileRepository;
    private final StaffProfileRepository staffProfileRepository;
    private final MenuItemRepository menuItemRepository;
    private final OrderDetailRepository orderDetailRepository;

    public OrderServiceImpl(OrderRepository orderRepository, RestaurantTableRepository tableRepository,
            CustomerProfileRepository customerProfileRepository, StaffProfileRepository staffProfileRepository,
            MenuItemRepository menuItemRepository, OrderDetailRepository orderDetailRepository) {
        this.orderRepository = orderRepository;
        this.tableRepository = tableRepository;
        this.customerProfileRepository = customerProfileRepository;
        this.staffProfileRepository = staffProfileRepository;
        this.menuItemRepository = menuItemRepository;
        this.orderDetailRepository = orderDetailRepository;
    }

    @Override
    @Transactional // Đảm bảo tất cả các thao tác DB trong hàm này đều thành công, hoặc sẽ rollback
                   // hết
    public OrderResponseDTO createOrder(CreateOrderRequestDTO requestDTO) {
        // 1. Khởi tạo Entity Order và set các thông tin cơ bản
        Order order = new Order();
        order.setGuestCount(requestDTO.getGuestCount());
        order.setSpecialRequest(requestDTO.getSpecialRequest());
        order.setStatus(OrderStatus.seated); // Mặc định trạng thái

        // 2. Lấy thông tin nhân viên tạo đơn (bắt buộc)
        StaffProfile staff = staffProfileRepository.findById(requestDTO.getStaffAccountId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Staff not found with id: " + requestDTO.getStaffAccountId()));
        order.setOpenedByStaff(staff);

        // 3. Xử lý bàn và loại đơn hàng
        if (requestDTO.getTableId() != null) {
            RestaurantTable table = tableRepository.findById(requestDTO.getTableId())
                    .orElseThrow(
                            () -> new ResourceNotFoundException("Table not found with id: " + requestDTO.getTableId()));
            if (table.getStatus() != TableStatus.available) {
                throw new IllegalStateException("Table " + table.getTableNumber() + " is not available.");
            }
            table.setStatus(TableStatus.occupied); // Đổi trạng thái bàn
            tableRepository.save(table); // Lưu lại trạng thái mới của bàn
            order.setTable(table);
        } else {
            // TODO: Xử lý cho đơn hàng giao đi (delivery) nếu cần
        }

        // 4. Xử lý khách hàng thân thiết (nếu có)
        if (requestDTO.getCustomerAccountId() != null) {
            CustomerProfile customer = customerProfileRepository.findById(requestDTO.getCustomerAccountId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Customer not found with id: " + requestDTO.getCustomerAccountId()));
            order.setCustomerAccount(customer);
        }

        // 5. Lưu Order vào DB để lấy orderId
        Order savedOrder = orderRepository.save(order);

        // 6. Lặp qua danh sách items để tạo OrderDetail
        List<OrderDetail> orderDetails = new ArrayList<>();
        for (CreateOrderRequestDTO.OrderItemRequestDTO itemDTO : requestDTO.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(itemDTO.getItemId())
                    .orElseThrow(
                            () -> new ResourceNotFoundException("Menu item not found with id: " + itemDTO.getItemId()));

            OrderDetail detail = new OrderDetail();
            detail.setOrder(savedOrder);
            detail.setItem(menuItem);
            detail.setQuantity(itemDTO.getQuantity());
            detail.setPriceAtTime(menuItem.getPrice()); // Lấy giá tại thời điểm order
            detail.setServedStatus(OrderDetailServedStatus.pending); // Mặc định
            detail.setAddedByStaff(staff); // Gán nhân viên đã thêm món

            orderDetails.add(detail);
        }

        // 7. Lưu tất cả OrderDetail vào DB
        orderDetailRepository.saveAll(orderDetails);
        savedOrder.setOrderDetails(orderDetails); // Cập nhật lại list order detail cho order

        // 8. Chuyển đổi sang DTO để trả về
        return mapToOrderResponseDTO(savedOrder);
    }

    @Override
    public List<OrderResponseDTO> getAll() {
        return orderRepository.findAllWithDetails().stream()
                .map(this::mapToOrderResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponseDTO getById(Integer id) {
        Order order = orderRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        return mapToOrderResponseDTO(order);
    }

    // Hàm helper để chuyển đổi từ Entity sang DTO
    private OrderResponseDTO mapToOrderResponseDTO(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setOrderId(order.getOrderId());
        if (order.getTable() != null) {
            dto.setTableNumber(order.getTable().getTableNumber());
        }
        dto.setStatus(order.getStatus());
        dto.setOrderType(order.getOrderType());
        dto.setGuestCount(order.getGuestCount());
        dto.setCreatedAt(order.getCreatedAt());

        if (order.getOrderDetails() != null) {
            dto.setOrderDetails(order.getOrderDetails().stream()
                    .map(this::mapToOrderDetailResponseDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    private OrderResponseDTO.OrderDetailResponseDTO mapToOrderDetailResponseDTO(OrderDetail detail) {
        OrderResponseDTO.OrderDetailResponseDTO dto = new OrderResponseDTO.OrderDetailResponseDTO();
        dto.setDetailId(detail.getDetailId());
        dto.setItemName(detail.getItem().getItemName());
        dto.setQuantity(detail.getQuantity());
        dto.setPriceAtTime(detail.getPriceAtTime());
        // Tính thành tiền cho mỗi món
        if (detail.getPriceAtTime() != null && detail.getQuantity() != null) {
            dto.setLineTotal(detail.getPriceAtTime().multiply(new BigDecimal(detail.getQuantity())));
        }
        return dto;
    }
}