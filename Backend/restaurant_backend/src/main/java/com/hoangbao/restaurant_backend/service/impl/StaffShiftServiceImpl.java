package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.CreateStaffShiftRequestDTO;
import com.hoangbao.restaurant_backend.dto.StaffShiftResponseDTO;
import com.hoangbao.restaurant_backend.entity.Shift;
import com.hoangbao.restaurant_backend.entity.StaffProfile;
import com.hoangbao.restaurant_backend.entity.StaffShift;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.ShiftRepository;
import com.hoangbao.restaurant_backend.repository.StaffProfileRepository;
import com.hoangbao.restaurant_backend.repository.StaffShiftRepository;
import com.hoangbao.restaurant_backend.service.StaffShiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StaffShiftServiceImpl implements StaffShiftService {

    private final StaffShiftRepository staffShiftRepository;
    private final StaffProfileRepository staffProfileRepository;
    private final ShiftRepository shiftRepository;

    @Autowired
    public StaffShiftServiceImpl(StaffShiftRepository staffShiftRepository,
            StaffProfileRepository staffProfileRepository, ShiftRepository shiftRepository) {
        this.staffShiftRepository = staffShiftRepository;
        this.staffProfileRepository = staffProfileRepository;
        this.shiftRepository = shiftRepository;
    }

    @Override
    public List<StaffShiftResponseDTO> getAll() {
        return staffShiftRepository.findAll().stream().map(this::mapToStaffShiftResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StaffShiftResponseDTO getById(Integer id) {
        StaffShift staffShift = staffShiftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff shift not found with id: " + id));
        return mapToStaffShiftResponseDTO(staffShift);
    }

    @Override
    @Transactional
    public StaffShiftResponseDTO createStaffShift(CreateStaffShiftRequestDTO dto) {
        StaffProfile staffProfile = staffProfileRepository.findById(dto.getAccountId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Staff profile not found with id: " + dto.getAccountId()));
        Shift shift = shiftRepository.findById(dto.getShiftId())
                .orElseThrow(() -> new ResourceNotFoundException("Shift not found with id: " + dto.getShiftId()));

        if (staffShiftRepository.existsByAccountIdAndShiftIdAndWorkDate(dto.getAccountId(), dto.getShiftId(),
                dto.getWorkDate())) {
            throw new IllegalStateException("Nhân viên đã có lịch ca này trong ngày");
        }

        StaffShift staffShift = new StaffShift();
        staffShift.setAccount(staffProfile);
        staffShift.setShift(shift);
        staffShift.setWorkDate(dto.getWorkDate());
        staffShift.setIsPresent(dto.getIsPresent() != null ? dto.getIsPresent() : false);

        StaffShift savedStaffShift = staffShiftRepository.save(staffShift);
        return mapToStaffShiftResponseDTO(savedStaffShift);
    }

    private StaffShiftResponseDTO mapToStaffShiftResponseDTO(StaffShift staffShift) {
        StaffShiftResponseDTO dto = new StaffShiftResponseDTO();
        dto.setStaffShiftId(staffShift.getStaffShiftId());
        dto.setStaffName(staffShift.getAccount().getFullName());
        dto.setShiftName(staffShift.getShift().getShiftName());
        dto.setStartTime(staffShift.getShift().getStartTime());
        dto.setEndTime(staffShift.getShift().getEndTime());
        dto.setWorkDate(staffShift.getWorkDate());
        dto.setIsPresent(staffShift.getIsPresent());
        return dto;
    }
}