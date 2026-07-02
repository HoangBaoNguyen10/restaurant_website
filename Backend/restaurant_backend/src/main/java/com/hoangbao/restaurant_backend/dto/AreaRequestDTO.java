package com.hoangbao.restaurant_backend.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class AreaRequestDTO {
    private String areaName;
    private BigDecimal surchargePercent;
}