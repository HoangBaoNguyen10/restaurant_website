package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.CreateOrderRequestDTO;
import com.hoangbao.restaurant_backend.dto.OrderResponseDTO;

import java.util.List;

public interface OrderService {
    OrderResponseDTO createOrder(CreateOrderRequestDTO requestDTO);

    List<OrderResponseDTO> getAll();

    OrderResponseDTO getById(Integer id);
}