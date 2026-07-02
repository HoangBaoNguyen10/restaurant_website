package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.OrderStatusLogResponseDTO;
import com.hoangbao.restaurant_backend.service.OrderStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order-status-logs")
@CrossOrigin(origins = "*")
public class OrderStatusLogController {

    private final OrderStatusLogService orderStatusLogService;

    @Autowired
    public OrderStatusLogController(OrderStatusLogService orderStatusLogService) {
        this.orderStatusLogService = orderStatusLogService;
    }

    @GetMapping
    public ResponseEntity<List<OrderStatusLogResponseDTO>> getAll() {
        return ResponseEntity.ok(orderStatusLogService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderStatusLogResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(orderStatusLogService.getById(id));
    }

}
