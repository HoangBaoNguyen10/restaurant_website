package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.CreateStaffShiftRequestDTO;
import com.hoangbao.restaurant_backend.dto.StaffShiftResponseDTO;

import java.util.List;

public interface StaffShiftService {
    List<StaffShiftResponseDTO> getAll();

    StaffShiftResponseDTO getById(Integer id);

    StaffShiftResponseDTO createStaffShift(CreateStaffShiftRequestDTO dto);
}