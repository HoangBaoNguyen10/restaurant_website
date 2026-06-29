package com.hoangbao.restaurant_backend.controller;

// import com.hoangbao.restaurant_backend.service.InvoiceService;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/invoices")
public class InvoiceController {

    // @Autowired
    // private InvoiceService invoiceService;

    // TODO: Create DTOs for Invoice

    @GetMapping
    public ResponseEntity<List<?>> getAll() { // Should return List<InvoiceResponseDTO>
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) { // Should return InvoiceResponseDTO
        // TODO: Chuyển đổi sang DTO
        return ResponseEntity.ok().build();
    }

}
