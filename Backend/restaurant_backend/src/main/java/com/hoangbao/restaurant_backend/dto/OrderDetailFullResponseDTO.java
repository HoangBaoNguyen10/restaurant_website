package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.OrderDetailServedStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderDetailFullResponseDTO {
    private Integer detailId;
    private Integer orderId;
    private String itemName;
    private Integer quantity;
    private BigDecimal priceAtTime;
    private OrderDetailServedStatus servedStatus;
    private String addedByStaffName;
    private LocalDateTime createdAt;
}