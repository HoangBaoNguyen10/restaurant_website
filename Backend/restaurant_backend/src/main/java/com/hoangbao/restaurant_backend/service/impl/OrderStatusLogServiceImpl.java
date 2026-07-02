package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.OrderStatusLogResponseDTO;
import com.hoangbao.restaurant_backend.entity.OrderStatusLog;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.OrderStatusLogRepository;
import com.hoangbao.restaurant_backend.service.OrderStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderStatusLogServiceImpl implements OrderStatusLogService {

    private final OrderStatusLogRepository orderStatusLogRepository;

    @Autowired
    public OrderStatusLogServiceImpl(OrderStatusLogRepository orderStatusLogRepository) {
        this.orderStatusLogRepository = orderStatusLogRepository;
    }

    @Override
    public List<OrderStatusLogResponseDTO> getAll() {
        return orderStatusLogRepository.findAll().stream().map(this::mapToOrderStatusLogResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrderStatusLogResponseDTO getById(Integer id) {
        OrderStatusLog log = orderStatusLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order status log not found with id: " + id));
        return mapToOrderStatusLogResponseDTO(log);
    }

    private OrderStatusLogResponseDTO mapToOrderStatusLogResponseDTO(OrderStatusLog log) {
        OrderStatusLogResponseDTO dto = new OrderStatusLogResponseDTO();
        dto.setLogId(log.getLogId());
        dto.setOrderId(log.getOrder().getOrderId());
        dto.setStatus(log.getStatus());
        dto.setUpdatedAt(log.getUpdatedAt());
        if (log.getUpdatedByStaff() != null) {
            dto.setUpdatedByStaffName(log.getUpdatedByStaff().getFullName());
        }
        dto.setNote(log.getNote());
        return dto;
    }
}