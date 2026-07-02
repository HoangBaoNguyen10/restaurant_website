package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.StaffProfileResponseDTO;
import com.hoangbao.restaurant_backend.dto.UpdateStaffProfileRequestDTO;

import java.util.List;

public interface StaffProfileService {
    List<StaffProfileResponseDTO> getAll();

    StaffProfileResponseDTO getById(Integer id);

    StaffProfileResponseDTO updateProfile(Integer id, UpdateStaffProfileRequestDTO dto);
}