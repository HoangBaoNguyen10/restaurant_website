package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.AssignVoucherRequestDTO;
import com.hoangbao.restaurant_backend.dto.CustomerVoucherResponseDTO;

import java.util.List;

public interface CustomerVoucherService {
    List<CustomerVoucherResponseDTO> getAll();

    CustomerVoucherResponseDTO getById(Integer id);

    CustomerVoucherResponseDTO assignVoucherToCustomer(AssignVoucherRequestDTO dto);
}