package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.OrderDetailService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order-details")
public class OrderDetailController {

    // @Autowired
    // private OrderDetailService orderDetailService;

    // TODO: Create DTOs for OrderDetail

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<OrderDetailResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return OrderDetailResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
