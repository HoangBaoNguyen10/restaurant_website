package com.hoangbao.restaurant_backend.dto;

import lombok.Data;

import java.math.BigDecimal;

// DTO để hiển thị thông tin một món ăn cho client
@Data
public class MenuItemResponseDTO {
    private Integer itemId;
    private String itemName;
    private String descriptionItem;
    private BigDecimal price;
    private Boolean isAvailable;
    private Integer categoryId;
    private String categoryName; // Trả về tên danh mục để client dễ hiển thị
}