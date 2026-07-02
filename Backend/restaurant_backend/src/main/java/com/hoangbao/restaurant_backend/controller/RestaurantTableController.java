package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.CreateTableRequestDTO;
import com.hoangbao.restaurant_backend.dto.TableResponseDTO;
import com.hoangbao.restaurant_backend.service.RestaurantTableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/restaurant-tables")
@CrossOrigin(origins = "*")
public class RestaurantTableController {

    private final RestaurantTableService restaurantTableService;

    @Autowired
    public RestaurantTableController(RestaurantTableService restaurantTableService) {
        this.restaurantTableService = restaurantTableService;
    }

    @PostMapping
    public ResponseEntity<TableResponseDTO> createTable(@RequestBody CreateTableRequestDTO createTableRequestDTO) {
        TableResponseDTO createdTable = restaurantTableService.createTable(createTableRequestDTO);
        return ResponseEntity.created(URI.create("/api/v1/restaurant-tables/" + createdTable.getTableId()))
                .body(createdTable);
    }

    @GetMapping // Should return List<RestaurantTableResponseDTO>
    public ResponseEntity<List<TableResponseDTO>> getAll() {
        return ResponseEntity.ok(restaurantTableService.getAllTables());
    }

    // GET by ID is not requested, but can be added later if needed.

}
