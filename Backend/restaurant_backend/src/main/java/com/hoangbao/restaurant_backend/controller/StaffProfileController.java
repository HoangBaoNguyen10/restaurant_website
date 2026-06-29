package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.StaffProfileService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/staff-profiles")
public class StaffProfileController {

    // @Autowired
    // private StaffProfileService staffProfileService;

    // TODO: Create DTOs for StaffProfile

    // @PutMapping("/{id}")
    // public ResponseEntity<?> updateProfile(@PathVariable Integer id, @RequestBody
    // Object updateProfileRequestDTO) {
    // // TODO: Implement in service layer
    // return ResponseEntity.ok().build();
    // }

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<StaffProfileResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return StaffProfileResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
