package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.RestaurantTableService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/restaurant-tables")
public class RestaurantTableController {

    // @Autowired
    // private RestaurantTableService restaurantTableService;

    // TODO: Create DTOs for RestaurantTable

    // @PostMapping
    // public ResponseEntity<?> createTable(@RequestBody Object
    // createTableRequestDTO) {
    // // TODO: Implement in service layer
    // return ResponseEntity.status(201).build();
    // }

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<RestaurantTableResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return RestaurantTableResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
