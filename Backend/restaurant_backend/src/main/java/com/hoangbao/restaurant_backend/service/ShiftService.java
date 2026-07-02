package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.CreateShiftRequestDTO;
import com.hoangbao.restaurant_backend.dto.ShiftResponseDTO;

import java.util.List;

public interface ShiftService {
    List<ShiftResponseDTO> getAll();

    ShiftResponseDTO getById(Integer id);

    ShiftResponseDTO createShift(CreateShiftRequestDTO dto);
}