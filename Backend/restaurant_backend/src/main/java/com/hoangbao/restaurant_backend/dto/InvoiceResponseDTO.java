package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.PaymentStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class InvoiceResponseDTO {
    private Integer invoiceId;
    private Integer orderId;
    private BigDecimal subTotal;
    private BigDecimal surchargeAmount;
    private BigDecimal discountAmount;
    private BigDecimal finalTotal;
    private PaymentStatus paymentStatus;
    private LocalDateTime createdAt;
    private String paymentMethod;
}