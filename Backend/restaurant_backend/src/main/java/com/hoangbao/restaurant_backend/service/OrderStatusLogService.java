package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.OrderStatusLogResponseDTO;

import java.util.List;

public interface OrderStatusLogService {
    List<OrderStatusLogResponseDTO> getAll();

    OrderStatusLogResponseDTO getById(Integer id);
}