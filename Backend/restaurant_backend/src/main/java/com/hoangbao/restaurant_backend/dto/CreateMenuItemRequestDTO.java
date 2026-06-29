package com.hoangbao.restaurant_backend.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateMenuItemRequestDTO {
    private Integer categoryId;
    private String itemName;
    private String descriptionItem;
    private BigDecimal price;
}