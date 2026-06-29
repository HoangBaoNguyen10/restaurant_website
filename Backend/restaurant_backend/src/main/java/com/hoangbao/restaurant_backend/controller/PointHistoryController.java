package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.PointHistoryService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/point-history")
public class PointHistoryController {

    // @Autowired
    // private PointHistoryService pointHistoryService;

    // TODO: Create DTOs for PointHistory

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<PointHistoryResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return PointHistoryResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
