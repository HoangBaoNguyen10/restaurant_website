package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.AreaRequestDTO;
import com.hoangbao.restaurant_backend.dto.AreaResponseDTO;
import com.hoangbao.restaurant_backend.service.AreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/areas")
@CrossOrigin(origins = "*")
public class AreaController {

    private final AreaService areaService;

    @Autowired
    public AreaController(AreaService areaService) {
        this.areaService = areaService;
    }

    @PostMapping
    public ResponseEntity<AreaResponseDTO> createArea(@RequestBody AreaRequestDTO areaRequestDTO) {
        AreaResponseDTO createdArea = areaService.createArea(areaRequestDTO);
        return ResponseEntity.created(URI.create("/api/v1/areas/" + createdArea.getAreaId())).body(createdArea);
    }

    @GetMapping // Should return List<AreaResponseDTO>
    public ResponseEntity<List<AreaResponseDTO>> getAll() {
        return ResponseEntity.ok(areaService.getAllAreas());
    }

    // GET by ID is not requested, but can be added later if needed.

}
