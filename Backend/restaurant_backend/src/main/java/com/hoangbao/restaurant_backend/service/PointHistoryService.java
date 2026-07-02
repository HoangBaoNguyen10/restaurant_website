package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.PointHistoryResponseDTO;

import java.util.List;

public interface PointHistoryService {
    List<PointHistoryResponseDTO> getAll();

    PointHistoryResponseDTO getById(Integer id);
}