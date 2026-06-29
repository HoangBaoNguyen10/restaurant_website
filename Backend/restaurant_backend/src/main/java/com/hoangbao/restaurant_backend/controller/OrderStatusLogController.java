package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.OrderStatusLogService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order-status-logs")
public class OrderStatusLogController {

    // @Autowired
    // private OrderStatusLogService orderStatusLogService;

    // TODO: Create DTOs for OrderStatusLog

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<OrderStatusLogResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return OrderStatusLogResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
