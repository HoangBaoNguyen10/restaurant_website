package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.StaffProfileResponseDTO;
import com.hoangbao.restaurant_backend.dto.UpdateStaffProfileRequestDTO;
import com.hoangbao.restaurant_backend.entity.StaffProfile;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.StaffProfileRepository;
import com.hoangbao.restaurant_backend.service.StaffProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StaffProfileServiceImpl implements StaffProfileService {

    private final StaffProfileRepository staffProfileRepository;

    @Autowired
    public StaffProfileServiceImpl(StaffProfileRepository staffProfileRepository) {
        this.staffProfileRepository = staffProfileRepository;
    }

    @Override
    public List<StaffProfileResponseDTO> getAll() {
        return staffProfileRepository.findAll().stream()
                .map(this::mapToStaffProfileResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StaffProfileResponseDTO getById(Integer id) {
        StaffProfile staffProfile = staffProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff profile not found with id: " + id));
        return mapToStaffProfileResponseDTO(staffProfile);
    }

    @Override
    @Transactional
    public StaffProfileResponseDTO updateProfile(Integer id, UpdateStaffProfileRequestDTO dto) {
        StaffProfile staffProfile = staffProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff profile not found with id: " + id));

        staffProfile.setFullName(dto.getFullName());
        staffProfile.setPosition(dto.getPosition());
        staffProfile.setSalaryRate(dto.getSalaryRate());

        StaffProfile updatedProfile = staffProfileRepository.save(staffProfile);
        return mapToStaffProfileResponseDTO(updatedProfile);
    }

    private StaffProfileResponseDTO mapToStaffProfileResponseDTO(StaffProfile staffProfile) {
        StaffProfileResponseDTO dto = new StaffProfileResponseDTO();
        dto.setAccountId(staffProfile.getId());
        dto.setFullName(staffProfile.getFullName());
        dto.setPosition(staffProfile.getPosition());
        dto.setHireDate(staffProfile.getHireDate());
        dto.setSalaryRate(staffProfile.getSalaryRate());
        dto.setPhone(staffProfile.getAccount().getPhone());
        dto.setEmail(staffProfile.getAccount().getEmail());
        return dto;
    }
}