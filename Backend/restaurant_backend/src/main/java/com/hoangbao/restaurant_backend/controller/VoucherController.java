package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.VoucherService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vouchers")
public class VoucherController {

    // @Autowired
    // private VoucherService voucherService;

    // TODO: Create DTOs for Voucher

    // @PostMapping
    // public ResponseEntity<?> createVoucher(@RequestBody Object
    // createVoucherRequestDTO) {
    // // TODO: Implement in service layer
    // return ResponseEntity.status(201).build();
    // }

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<VoucherResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return VoucherResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
