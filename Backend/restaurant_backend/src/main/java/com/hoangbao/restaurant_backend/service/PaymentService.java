package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.PaymentResponseDTO;

import java.util.List;

public interface PaymentService {
    List<PaymentResponseDTO> getAll();

    PaymentResponseDTO getById(Integer id);
}