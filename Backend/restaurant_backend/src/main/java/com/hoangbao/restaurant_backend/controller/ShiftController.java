package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.CreateShiftRequestDTO;
import com.hoangbao.restaurant_backend.dto.ShiftResponseDTO;
import com.hoangbao.restaurant_backend.service.ShiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/shifts")
@CrossOrigin(origins = "*")
public class ShiftController {

    private final ShiftService shiftService;

    @Autowired
    public ShiftController(ShiftService shiftService) {
        this.shiftService = shiftService;
    }

    @PostMapping
    public ResponseEntity<ShiftResponseDTO> createShift(@RequestBody CreateShiftRequestDTO createShiftRequestDTO) {
        ShiftResponseDTO createdShift = shiftService.createShift(createShiftRequestDTO);
        return ResponseEntity.created(URI.create("/api/v1/shifts/" + createdShift.getShiftId())).body(createdShift);
    }

    @GetMapping
    public ResponseEntity<List<ShiftResponseDTO>> getAll() {
        return ResponseEntity.ok(shiftService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShiftResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(shiftService.getById(id));
    }

}
