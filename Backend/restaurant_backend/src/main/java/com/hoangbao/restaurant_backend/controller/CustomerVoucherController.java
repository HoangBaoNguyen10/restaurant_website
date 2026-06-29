package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.CustomerVoucherService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customer-vouchers")
public class CustomerVoucherController {

    // @Autowired
    // private CustomerVoucherService customerVoucherService;

    // TODO: Create DTOs for CustomerVoucher

    // @PostMapping("/assign")
    // public ResponseEntity<?> assignVoucherToCustomer(@RequestBody Object
    // assignVoucherRequestDTO) {
    // // TODO: Implement in service layer
    // return ResponseEntity.ok().build();
    // }

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<CustomerVoucherResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return CustomerVoucherResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
