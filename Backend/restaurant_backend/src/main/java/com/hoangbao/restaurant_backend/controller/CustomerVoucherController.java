package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.AssignVoucherRequestDTO;
import com.hoangbao.restaurant_backend.dto.CustomerVoucherResponseDTO;
import com.hoangbao.restaurant_backend.service.CustomerVoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customer-vouchers")
@CrossOrigin(origins = "*")
public class CustomerVoucherController {

    private final CustomerVoucherService customerVoucherService;

    @Autowired
    public CustomerVoucherController(CustomerVoucherService customerVoucherService) {
        this.customerVoucherService = customerVoucherService;
    }

    @PostMapping("/assign")
    public ResponseEntity<CustomerVoucherResponseDTO> assignVoucherToCustomer(
            @RequestBody AssignVoucherRequestDTO assignVoucherRequestDTO) {
        CustomerVoucherResponseDTO assignedVoucher = customerVoucherService
                .assignVoucherToCustomer(assignVoucherRequestDTO);
        return ResponseEntity.ok(assignedVoucher);
    }

    @GetMapping
    public ResponseEntity<List<CustomerVoucherResponseDTO>> getAll() {
        return ResponseEntity.ok(customerVoucherService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerVoucherResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(customerVoucherService.getById(id));
    }

}
