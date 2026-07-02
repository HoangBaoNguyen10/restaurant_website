package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.StaffProfileResponseDTO;
import com.hoangbao.restaurant_backend.dto.UpdateStaffProfileRequestDTO;
import com.hoangbao.restaurant_backend.service.StaffProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/staff-profiles")
@CrossOrigin(origins = "*")
public class StaffProfileController {

    private final StaffProfileService staffProfileService;

    @Autowired
    public StaffProfileController(StaffProfileService staffProfileService) {
        this.staffProfileService = staffProfileService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<StaffProfileResponseDTO> updateProfile(@PathVariable Integer id,
            @RequestBody UpdateStaffProfileRequestDTO updateProfileRequestDTO) {
        StaffProfileResponseDTO updatedProfile = staffProfileService.updateProfile(id, updateProfileRequestDTO);
        return ResponseEntity.ok(updatedProfile);
    }

    @GetMapping
    public ResponseEntity<List<StaffProfileResponseDTO>> getAll() {
        return ResponseEntity.ok(staffProfileService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffProfileResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(staffProfileService.getById(id));
    }

}
