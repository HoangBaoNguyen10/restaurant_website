package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.CreateStaffShiftRequestDTO;
import com.hoangbao.restaurant_backend.dto.StaffShiftResponseDTO;
import com.hoangbao.restaurant_backend.service.StaffShiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/staff-shifts")
@CrossOrigin(origins = "*")
public class StaffShiftController {

    private final StaffShiftService staffShiftService;

    @Autowired
    public StaffShiftController(StaffShiftService staffShiftService) {
        this.staffShiftService = staffShiftService;
    }

    @PostMapping
    public ResponseEntity<StaffShiftResponseDTO> createStaffShift(
            @RequestBody CreateStaffShiftRequestDTO createStaffShiftRequestDTO) {
        StaffShiftResponseDTO createdStaffShift = staffShiftService.createStaffShift(createStaffShiftRequestDTO);
        return ResponseEntity.created(URI.create("/api/v1/staff-shifts/" + createdStaffShift.getStaffShiftId()))
                .body(createdStaffShift);
    }

    @GetMapping
    public ResponseEntity<List<StaffShiftResponseDTO>> getAll() {
        return ResponseEntity.ok(staffShiftService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffShiftResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(staffShiftService.getById(id));
    }

}
