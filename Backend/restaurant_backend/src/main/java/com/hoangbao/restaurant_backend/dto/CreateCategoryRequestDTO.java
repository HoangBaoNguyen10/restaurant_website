package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.CategoryType;
import lombok.Data;

@Data
public class CreateCategoryRequestDTO {
    private String categoryName;
    private CategoryType categoryType;
}