package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.OrderDetailFullResponseDTO;
import com.hoangbao.restaurant_backend.service.OrderDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order-details")
@CrossOrigin(origins = "*")
public class OrderDetailController {

    private final OrderDetailService orderDetailService;

    @Autowired
    public OrderDetailController(OrderDetailService orderDetailService) {
        this.orderDetailService = orderDetailService;
    }

    @GetMapping
    public ResponseEntity<List<OrderDetailFullResponseDTO>> getAll() {
        return ResponseEntity.ok(orderDetailService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDetailFullResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(orderDetailService.getById(id));
    }

}
