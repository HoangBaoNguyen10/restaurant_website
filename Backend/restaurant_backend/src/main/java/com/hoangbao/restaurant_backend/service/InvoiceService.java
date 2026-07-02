package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.CheckoutRequestDTO;
import com.hoangbao.restaurant_backend.dto.InvoiceResponseDTO;

import java.util.List;

public interface InvoiceService {
    InvoiceResponseDTO checkoutOrder(CheckoutRequestDTO request);

    List<InvoiceResponseDTO> getAll();

    InvoiceResponseDTO getById(Integer id);
}