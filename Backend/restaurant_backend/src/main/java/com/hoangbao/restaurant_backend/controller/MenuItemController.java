package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.CreateMenuItemRequestDTO;
import com.hoangbao.restaurant_backend.dto.MenuItemResponseDTO;
// import com.hoangbao.restaurant_backend.service.MenuItemService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/menu-items")
public class MenuItemController {

    // @Autowired
    // private MenuItemService menuItemService;

    // TODO: Triển khai các phương thức trong MenuItemService
    // TODO: Thêm xử lý ngoại lệ và phân quyền

    @PostMapping
    public ResponseEntity<MenuItemResponseDTO> createMenuItem(@RequestBody CreateMenuItemRequestDTO requestDTO) {
        // TODO: Implement in service layer
        return ResponseEntity.status(201).build();
    }

    @GetMapping
    public ResponseEntity<List<MenuItemResponseDTO>> getAll() {
        // TODO: Implement logic in service and map to DTOs
        return ResponseEntity.ok().build(); // Placeholder
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponseDTO> getById(@PathVariable Integer id) {
        // TODO: Implement logic in service and map to DTO
        return ResponseEntity.ok().build(); // Placeholder
    }

}
