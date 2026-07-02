package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.CreateVoucherRequestDTO;
import com.hoangbao.restaurant_backend.dto.VoucherResponseDTO;
import com.hoangbao.restaurant_backend.entity.Voucher;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.VoucherRepository;
import com.hoangbao.restaurant_backend.service.VoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VoucherServiceImpl implements VoucherService {

    private final VoucherRepository voucherRepository;

    @Autowired
    public VoucherServiceImpl(VoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @Override
    public List<VoucherResponseDTO> getAll() {
        return voucherRepository.findAll().stream().map(this::mapToVoucherResponseDTO).collect(Collectors.toList());
    }

    @Override
    public VoucherResponseDTO getById(Integer id) {
        Voucher voucher = voucherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Voucher not found with id: " + id));
        return mapToVoucherResponseDTO(voucher);
    }

    @Override
    @Transactional
    public VoucherResponseDTO createVoucher(CreateVoucherRequestDTO dto) {
        if (voucherRepository.existsByCodeDiscount(dto.getCodeDiscount())) {
            throw new IllegalStateException("Voucher code already exists");
        }
        Voucher voucher = new Voucher();
        voucher.setCodeDiscount(dto.getCodeDiscount());
        voucher.setDiscountValue(dto.getDiscountValue());
        voucher.setDiscountType(dto.getDiscountType());
        voucher.setPointCost(dto.getPointCost());
        voucher.setMinOrderValue(dto.getMinOrderValue());
        voucher.setUsageLimit(dto.getUsageLimit());
        voucher.setExpiryDate(dto.getExpiryDate());
        voucher.setUsedCount(0);
        voucher.setIsActive(true);

        Voucher savedVoucher = voucherRepository.save(voucher);
        return mapToVoucherResponseDTO(savedVoucher);
    }

    private VoucherResponseDTO mapToVoucherResponseDTO(Voucher voucher) {
        VoucherResponseDTO dto = new VoucherResponseDTO();
        dto.setVoucherId(voucher.getVoucherId());
        dto.setCodeDiscount(voucher.getCodeDiscount());
        dto.setDiscountValue(voucher.getDiscountValue());
        dto.setDiscountType(voucher.getDiscountType());
        dto.setPointCost(voucher.getPointCost());
        dto.setMinOrderValue(voucher.getMinOrderValue());
        dto.setUsageLimit(voucher.getUsageLimit());
        dto.setUsedCount(voucher.getUsedCount());
        dto.setExpiryDate(voucher.getExpiryDate());
        dto.setIsActive(voucher.getIsActive());
        return dto;
    }
}