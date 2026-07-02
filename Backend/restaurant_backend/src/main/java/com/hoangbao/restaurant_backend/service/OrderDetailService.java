package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.OrderDetailFullResponseDTO;

import java.util.List;

public interface OrderDetailService {
    List<OrderDetailFullResponseDTO> getAll();

    OrderDetailFullResponseDTO getById(Integer id);
}