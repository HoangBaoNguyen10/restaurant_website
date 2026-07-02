package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.CategoryResponseDTO;
import com.hoangbao.restaurant_backend.dto.CreateCategoryRequestDTO;
import com.hoangbao.restaurant_backend.entity.Category;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.CategoryRepository;
import com.hoangbao.restaurant_backend.service.CategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category findById(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    @Override
    @Transactional
    public CategoryResponseDTO createCategory(CreateCategoryRequestDTO requestDTO) {
        Category category = new Category();
        category.setCategoryName(requestDTO.getCategoryName());
        category.setCategoryType(requestDTO.getCategoryType());

        Category savedCategory = categoryRepository.save(category);

        return mapToCategoryResponseDTO(savedCategory);
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(this::mapToCategoryResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponseDTO getCategoryById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        return mapToCategoryResponseDTO(category);
    }

    private CategoryResponseDTO mapToCategoryResponseDTO(Category category) {
        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setCategoryId(category.getCategoryId());
        dto.setCategoryName(category.getCategoryName());
        dto.setCategoryType(category.getCategoryType());
        return dto;
    }
}