package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.CreateOrderRequestDTO;
import com.hoangbao.restaurant_backend.dto.OrderResponseDTO;
// import com.hoangbao.restaurant_backend.service.OrderService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    // @Autowired
    // private OrderService orderService;

    // TODO: Triển khai các phương thức trong OrderService
    // TODO: Thêm xử lý ngoại lệ

    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody CreateOrderRequestDTO requestDTO) {
        // TODO: Implement in service layer
        return ResponseEntity.status(201).build(); // 201 Created
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAll() {
        // TODO: Implement logic in service and map to DTOs
        return ResponseEntity.ok().build(); // Placeholder
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getById(@PathVariable Integer id) {
        // TODO: Implement logic in service and map to DTO
        return ResponseEntity.ok().build(); // Placeholder
    }

}
