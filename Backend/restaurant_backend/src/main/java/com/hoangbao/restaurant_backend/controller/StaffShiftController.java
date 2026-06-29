package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.StaffShiftService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/staff-shifts")
public class StaffShiftController {

    // @Autowired
    // private StaffShiftService staffShiftService;

    // TODO: Create DTOs for StaffShift

    // @PostMapping
    // public ResponseEntity<?> createStaffShift(@RequestBody Object
    // createStaffShiftRequestDTO) {
    // // TODO: Implement in service layer
    // return ResponseEntity.status(201).build();
    // }

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<StaffShiftResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return StaffShiftResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
