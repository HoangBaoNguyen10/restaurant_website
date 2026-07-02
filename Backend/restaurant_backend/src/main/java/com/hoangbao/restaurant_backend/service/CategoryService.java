package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.CategoryResponseDTO;
import com.hoangbao.restaurant_backend.dto.CreateCategoryRequestDTO;
import com.hoangbao.restaurant_backend.entity.Category;

import java.util.List;

public interface CategoryService {
    Category findById(Integer id);

    CategoryResponseDTO createCategory(CreateCategoryRequestDTO requestDTO);

    List<CategoryResponseDTO> getAllCategories();

    CategoryResponseDTO getCategoryById(Integer id);
}