package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.ShiftService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/shifts")
public class ShiftController {

    // @Autowired
    // private ShiftService shiftService;

    // TODO: Create DTOs for Shift

    // @PostMapping
    // public ResponseEntity<?> createShift(@RequestBody Object
    // createShiftRequestDTO) {
    // // TODO: Implement in service layer
    // return ResponseEntity.status(201).build();
    // }

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<ShiftResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return ShiftResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
