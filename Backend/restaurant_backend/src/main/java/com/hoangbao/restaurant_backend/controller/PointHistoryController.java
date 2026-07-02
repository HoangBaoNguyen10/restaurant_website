package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.PointHistoryResponseDTO;
import com.hoangbao.restaurant_backend.service.PointHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/point-history")
@CrossOrigin(origins = "*")
public class PointHistoryController {

    private final PointHistoryService pointHistoryService;

    @Autowired
    public PointHistoryController(PointHistoryService pointHistoryService) {
        this.pointHistoryService = pointHistoryService;
    }

    @GetMapping
    public ResponseEntity<List<PointHistoryResponseDTO>> getAll() {
        return ResponseEntity.ok(pointHistoryService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PointHistoryResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(pointHistoryService.getById(id));
    }

}
