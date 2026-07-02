package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.AssignVoucherRequestDTO;
import com.hoangbao.restaurant_backend.dto.CustomerVoucherResponseDTO;
import com.hoangbao.restaurant_backend.entity.*;
import com.hoangbao.restaurant_backend.enums.CustomerVoucherStatus;
import com.hoangbao.restaurant_backend.enums.PointActionType;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.CustomerProfileRepository;
import com.hoangbao.restaurant_backend.repository.CustomerVoucherRepository;
import com.hoangbao.restaurant_backend.repository.PointHistoryRepository;
import com.hoangbao.restaurant_backend.repository.VoucherRepository;
import com.hoangbao.restaurant_backend.service.CustomerVoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerVoucherServiceImpl implements CustomerVoucherService {

    private final CustomerVoucherRepository customerVoucherRepository;
    private final CustomerProfileRepository customerProfileRepository;
    private final VoucherRepository voucherRepository;
    private final PointHistoryRepository pointHistoryRepository;

    @Autowired
    public CustomerVoucherServiceImpl(CustomerVoucherRepository customerVoucherRepository,
            CustomerProfileRepository customerProfileRepository, VoucherRepository voucherRepository,
            PointHistoryRepository pointHistoryRepository) {
        this.customerVoucherRepository = customerVoucherRepository;
        this.customerProfileRepository = customerProfileRepository;
        this.voucherRepository = voucherRepository;
        this.pointHistoryRepository = pointHistoryRepository;
    }

    @Override
    public List<CustomerVoucherResponseDTO> getAll() {
        return customerVoucherRepository.findAll().stream().map(this::mapToCustomerVoucherResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerVoucherResponseDTO getById(Integer id) {
        CustomerVoucher customerVoucher = customerVoucherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer voucher not found with id: " + id));
        return mapToCustomerVoucherResponseDTO(customerVoucher);
    }

    @Override
    @Transactional
    public CustomerVoucherResponseDTO assignVoucherToCustomer(AssignVoucherRequestDTO dto) {
        CustomerProfile customerProfile = customerProfileRepository.findById(dto.getCustomerAccountId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + dto.getCustomerAccountId()));
        Voucher voucher = voucherRepository.findById(dto.getVoucherId())
                .orElseThrow(() -> new ResourceNotFoundException("Voucher not found with id: " + dto.getVoucherId()));

        if (!voucher.getIsActive() || voucher.getExpiryDate().isBefore(LocalDate.now())) {
            throw new IllegalStateException("Voucher is not active or has expired.");
        }

        if (voucher.getUsageLimit() != null && voucher.getUsedCount() >= voucher.getUsageLimit()) {
            throw new IllegalStateException("Voucher đã hết lượt sử dụng");
        }

        if (customerProfile.getLoyaltyPoints() < voucher.getPointCost()) {
            throw new IllegalStateException("Không đủ điểm tích lũy");
        }

        customerProfile.setLoyaltyPoints(customerProfile.getLoyaltyPoints() - voucher.getPointCost());
        customerProfileRepository.save(customerProfile);

        PointHistory pointHistory = new PointHistory();
        pointHistory.setAccount(customerProfile);
        pointHistory.setPointsChanged(-voucher.getPointCost());
        pointHistory.setActionType(PointActionType.spend); // Using 'spend' as 'redeem' is not available
        pointHistory.setDescription("Đổi điểm lấy voucher " + voucher.getCodeDiscount());
        pointHistoryRepository.save(pointHistory);

        CustomerVoucher customerVoucher = new CustomerVoucher();
        customerVoucher.setAccount(customerProfile);
        customerVoucher.setVoucher(voucher);
        customerVoucher.setStatus(CustomerVoucherStatus.unused);
        customerVoucher.setAcquiredAt(LocalDateTime.now());
        CustomerVoucher savedCustomerVoucher = customerVoucherRepository.save(customerVoucher);

        return mapToCustomerVoucherResponseDTO(savedCustomerVoucher);
    }

    private CustomerVoucherResponseDTO mapToCustomerVoucherResponseDTO(CustomerVoucher cv) {
        CustomerVoucherResponseDTO dto = new CustomerVoucherResponseDTO();
        dto.setCustomerVoucherId(cv.getCustomerVoucherId());
        dto.setCustomerName(cv.getAccount().getFullName());
        dto.setVoucherCode(cv.getVoucher().getCodeDiscount());
        dto.setDiscountValue(cv.getVoucher().getDiscountValue());
        dto.setDiscountType(cv.getVoucher().getDiscountType());
        dto.setStatus(cv.getStatus());
        dto.setAcquiredAt(cv.getAcquiredAt());
        dto.setUsedAt(cv.getUsedAt());
        return dto;
    }
}