package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.PointHistoryResponseDTO;
import com.hoangbao.restaurant_backend.entity.PointHistory;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.PointHistoryRepository;
import com.hoangbao.restaurant_backend.service.PointHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PointHistoryServiceImpl implements PointHistoryService {

    private final PointHistoryRepository pointHistoryRepository;

    @Autowired
    public PointHistoryServiceImpl(PointHistoryRepository pointHistoryRepository) {
        this.pointHistoryRepository = pointHistoryRepository;
    }

    @Override
    public List<PointHistoryResponseDTO> getAll() {
        return pointHistoryRepository.findAll().stream().map(this::mapToPointHistoryResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PointHistoryResponseDTO getById(Integer id) {
        PointHistory pointHistory = pointHistoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Point history not found with id: " + id));
        return mapToPointHistoryResponseDTO(pointHistory);
    }

    private PointHistoryResponseDTO mapToPointHistoryResponseDTO(PointHistory pointHistory) {
        PointHistoryResponseDTO dto = new PointHistoryResponseDTO();
        dto.setHistoryId(pointHistory.getHistoryId());
        dto.setCustomerName(pointHistory.getAccount().getFullName());
        if (pointHistory.getOrder() != null) {
            dto.setOrderId(pointHistory.getOrder().getOrderId());
        }
        dto.setPointsChanged(pointHistory.getPointsChanged());
        dto.setActionType(pointHistory.getActionType());
        dto.setDescription(pointHistory.getDescription());
        dto.setCreatedAt(pointHistory.getCreatedAt());
        return dto;
    }
}