package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.CreateMenuItemRequestDTO;
import com.hoangbao.restaurant_backend.dto.MenuItemResponseDTO;
import com.hoangbao.restaurant_backend.entity.Category;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.entity.MenuItem;
import com.hoangbao.restaurant_backend.repository.MenuItemRepository;
import com.hoangbao.restaurant_backend.service.CategoryService;
import com.hoangbao.restaurant_backend.service.MenuItemService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuItemServiceImpl implements MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final CategoryService categoryService;

    public MenuItemServiceImpl(MenuItemRepository menuItemRepository, CategoryService categoryService) {
        this.menuItemRepository = menuItemRepository;
        this.categoryService = categoryService;
    }

    @Override
    @Transactional
    public MenuItemResponseDTO createMenuItem(CreateMenuItemRequestDTO requestDTO) {
        // Tìm Category từ DB
        Category category = categoryService.findById(requestDTO.getCategoryId());

        // Map dữ liệu từ DTO sang Entity
        MenuItem menuItem = new MenuItem();
        menuItem.setItemName(requestDTO.getItemName());
        menuItem.setDescriptionItem(requestDTO.getDescriptionItem());
        menuItem.setPrice(requestDTO.getPrice());
        menuItem.setCategory(category);
        menuItem.setIsAvailable(true); // Mặc định là có sẵn

        // Lưu vào DB
        MenuItem savedMenuItem = menuItemRepository.save(menuItem);

        // Map từ Entity đã lưu sang DTO để trả về
        return mapToMenuItemResponseDTO(savedMenuItem);
    }

    @Override
    public List<MenuItemResponseDTO> getAllMenuItems() {
        return menuItemRepository.findAll().stream()
                .map(this::mapToMenuItemResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MenuItemResponseDTO getMenuItemById(Integer id) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));
        return mapToMenuItemResponseDTO(menuItem);
    }

    // Hàm helper để chuyển đổi từ Entity sang DTO
    private MenuItemResponseDTO mapToMenuItemResponseDTO(MenuItem menuItem) {
        MenuItemResponseDTO dto = new MenuItemResponseDTO();
        dto.setItemId(menuItem.getItemId());
        dto.setItemName(menuItem.getItemName());
        dto.setDescriptionItem(menuItem.getDescriptionItem());
        dto.setPrice(menuItem.getPrice());
        dto.setIsAvailable(menuItem.getIsAvailable());
        dto.setCategoryId(menuItem.getCategory().getCategoryId());
        dto.setCategoryName(menuItem.getCategory().getCategoryName());
        return dto;
    }
}