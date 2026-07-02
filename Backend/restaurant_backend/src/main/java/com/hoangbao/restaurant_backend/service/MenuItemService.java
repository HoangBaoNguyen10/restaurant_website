package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.CreateMenuItemRequestDTO;
import com.hoangbao.restaurant_backend.dto.MenuItemResponseDTO;

import java.util.List;

public interface MenuItemService {
    MenuItemResponseDTO createMenuItem(CreateMenuItemRequestDTO requestDTO);

    List<MenuItemResponseDTO> getAllMenuItems();

    MenuItemResponseDTO getMenuItemById(Integer id);
}