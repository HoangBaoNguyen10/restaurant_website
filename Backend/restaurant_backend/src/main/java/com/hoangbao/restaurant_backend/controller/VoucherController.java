package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.CreateVoucherRequestDTO;
import com.hoangbao.restaurant_backend.dto.VoucherResponseDTO;
import com.hoangbao.restaurant_backend.service.VoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/vouchers")
@CrossOrigin(origins = "*")
public class VoucherController {

    private final VoucherService voucherService;

    @Autowired
    public VoucherController(VoucherService voucherService) {
        this.voucherService = voucherService;
    }

    @PostMapping
    public ResponseEntity<VoucherResponseDTO> createVoucher(
            @RequestBody CreateVoucherRequestDTO createVoucherRequestDTO) {
        VoucherResponseDTO createdVoucher = voucherService.createVoucher(createVoucherRequestDTO);
        return ResponseEntity.created(URI.create("/api/v1/vouchers/" + createdVoucher.getVoucherId()))
                .body(createdVoucher);
    }

    @GetMapping
    public ResponseEntity<List<VoucherResponseDTO>> getAll() {
        return ResponseEntity.ok(voucherService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VoucherResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(voucherService.getById(id));
    }

}
