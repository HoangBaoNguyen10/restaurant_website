package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.CategoryType;
import lombok.Data;

@Data
public class CategoryResponseDTO {
    private Integer categoryId;
    private String categoryName;
    private CategoryType categoryType;
}