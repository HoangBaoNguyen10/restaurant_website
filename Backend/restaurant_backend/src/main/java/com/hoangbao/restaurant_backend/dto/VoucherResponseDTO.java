package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.DiscountType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class VoucherResponseDTO {
    private Integer voucherId;
    private String codeDiscount;
    private BigDecimal discountValue;
    private DiscountType discountType;
    private Integer pointCost;
    private BigDecimal minOrderValue;
    private Integer usageLimit;
    private Integer usedCount;
    private LocalDate expiryDate;
    private Boolean isActive;
}