package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.CategoryService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    // @Autowired
    // private CategoryService categoryService;

    // TODO: Create DTOs for Category

    // @PostMapping
    // public ResponseEntity<?> createCategory(@RequestBody Object
    // createCategoryRequestDTO) {
    // // TODO: Implement in service layer
    // return ResponseEntity.status(201).build();
    // }

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<CategoryResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return CategoryResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
