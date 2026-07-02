package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.CustomerVoucherStatus;
import com.hoangbao.restaurant_backend.enums.DiscountType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CustomerVoucherResponseDTO {
    private Integer customerVoucherId;
    private String customerName;
    private String voucherCode;
    private BigDecimal discountValue;
    private DiscountType discountType;
    private CustomerVoucherStatus status;
    private LocalDateTime acquiredAt;
    private LocalDateTime usedAt;
}