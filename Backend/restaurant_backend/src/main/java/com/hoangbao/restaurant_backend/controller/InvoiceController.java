package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.CheckoutRequestDTO;
import com.hoangbao.restaurant_backend.dto.InvoiceResponseDTO;
import com.hoangbao.restaurant_backend.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/invoices")
@CrossOrigin(origins = "*")
public class InvoiceController {

    private final InvoiceService invoiceService;

    @Autowired
    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<InvoiceResponseDTO> checkoutOrder(@RequestBody CheckoutRequestDTO request) {
        InvoiceResponseDTO createdInvoice = invoiceService.checkoutOrder(request);
        URI location = URI.create(String.format("/api/v1/invoices/%d", createdInvoice.getInvoiceId()));
        return ResponseEntity.created(location)
                .body(createdInvoice);
    }

    @GetMapping
    public ResponseEntity<List<InvoiceResponseDTO>> getAll() {
        return ResponseEntity.ok(invoiceService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(invoiceService.getById(id));
    }

}
