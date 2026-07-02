package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.OrderDetailFullResponseDTO;
import com.hoangbao.restaurant_backend.entity.OrderDetail;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.OrderDetailRepository;
import com.hoangbao.restaurant_backend.service.OrderDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderDetailServiceImpl implements OrderDetailService {

    private final OrderDetailRepository orderDetailRepository;

    @Autowired
    public OrderDetailServiceImpl(OrderDetailRepository orderDetailRepository) {
        this.orderDetailRepository = orderDetailRepository;
    }

    @Override
    public List<OrderDetailFullResponseDTO> getAll() {
        return orderDetailRepository.findAllWithDetails().stream().map(this::mapToOrderDetailFullResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrderDetailFullResponseDTO getById(Integer id) {
        OrderDetail orderDetail = orderDetailRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order detail not found with id: " + id));
        return mapToOrderDetailFullResponseDTO(orderDetail);
    }

    private OrderDetailFullResponseDTO mapToOrderDetailFullResponseDTO(OrderDetail detail) {
        OrderDetailFullResponseDTO dto = new OrderDetailFullResponseDTO();
        dto.setDetailId(detail.getDetailId());
        dto.setOrderId(detail.getOrder().getOrderId());
        dto.setItemName(detail.getItem().getItemName());
        dto.setQuantity(detail.getQuantity());
        dto.setPriceAtTime(detail.getPriceAtTime());
        dto.setServedStatus(detail.getServedStatus());
        if (detail.getAddedByStaff() != null) {
            dto.setAddedByStaffName(detail.getAddedByStaff().getFullName());
        }
        dto.setCreatedAt(detail.getCreatedAt());
        return dto;
    }
}