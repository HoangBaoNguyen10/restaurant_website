package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.AreaService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/areas")
public class AreaController {

    // @Autowired
    // private AreaService areaService;

    // TODO: Create DTOs for Area

    // @PostMapping
    // public ResponseEntity<?> createArea(@RequestBody Object createAreaRequestDTO)
    // {
    // // TODO: Implement in service layer
    // return ResponseEntity.status(201).build();
    // }

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<AreaResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return AreaResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
