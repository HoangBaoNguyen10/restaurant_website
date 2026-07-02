package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.CreateVoucherRequestDTO;
import com.hoangbao.restaurant_backend.dto.VoucherResponseDTO;

import java.util.List;

public interface VoucherService {
    List<VoucherResponseDTO> getAll();

    VoucherResponseDTO getById(Integer id);

    VoucherResponseDTO createVoucher(CreateVoucherRequestDTO dto);
}