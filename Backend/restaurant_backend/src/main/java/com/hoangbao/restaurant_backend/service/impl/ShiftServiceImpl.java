package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.CreateShiftRequestDTO;
import com.hoangbao.restaurant_backend.dto.ShiftResponseDTO;
import com.hoangbao.restaurant_backend.entity.Shift;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.ShiftRepository;
import com.hoangbao.restaurant_backend.service.ShiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShiftServiceImpl implements ShiftService {

    private final ShiftRepository shiftRepository;

    @Autowired
    public ShiftServiceImpl(ShiftRepository shiftRepository) {
        this.shiftRepository = shiftRepository;
    }

    @Override
    public List<ShiftResponseDTO> getAll() {
        return shiftRepository.findAll().stream().map(this::mapToShiftResponseDTO).collect(Collectors.toList());
    }

    @Override
    public ShiftResponseDTO getById(Integer id) {
        Shift shift = shiftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shift not found with id: " + id));
        return mapToShiftResponseDTO(shift);
    }

    @Override
    @Transactional
    public ShiftResponseDTO createShift(CreateShiftRequestDTO dto) {
        if (dto.getEndTime().isBefore(dto.getStartTime())) {
            throw new IllegalArgumentException("End time must be after start time");
        }
        Shift shift = new Shift();
        shift.setShiftName(dto.getShiftName());
        shift.setStartTime(dto.getStartTime());
        shift.setEndTime(dto.getEndTime());
        Shift savedShift = shiftRepository.save(shift);
        return mapToShiftResponseDTO(savedShift);
    }

    private ShiftResponseDTO mapToShiftResponseDTO(Shift shift) {
        ShiftResponseDTO dto = new ShiftResponseDTO();
        dto.setShiftId(shift.getShiftId());
        dto.setShiftName(shift.getShiftName());
        dto.setStartTime(shift.getStartTime());
        dto.setEndTime(shift.getEndTime());
        return dto;
    }
}