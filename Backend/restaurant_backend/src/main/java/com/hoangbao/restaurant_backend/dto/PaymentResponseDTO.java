package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.PaymentMethod;
import com.hoangbao.restaurant_backend.enums.PaymentType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentResponseDTO {
    private Integer paymentId;
    private Integer invoiceId;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
    private PaymentType paymentType;
    private String transactionCode;
    private LocalDateTime paidAt;
}