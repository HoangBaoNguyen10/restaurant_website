package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.CreateMenuItemRequestDTO;
import com.hoangbao.restaurant_backend.dto.MenuItemResponseDTO;
import com.hoangbao.restaurant_backend.service.MenuItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/menu-items")
@CrossOrigin(origins = "*")
public class MenuItemController {

    private final MenuItemService menuItemService;

    @Autowired
    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    // TODO: Thêm phân quyền (ví dụ: chỉ Admin được tạo/sửa/xóa)

    @PostMapping
    public ResponseEntity<MenuItemResponseDTO> createMenuItem(@RequestBody CreateMenuItemRequestDTO requestDTO) {
        MenuItemResponseDTO createdItem = menuItemService.createMenuItem(requestDTO);
        return ResponseEntity.created(URI.create("/api/v1/menu-items/" + createdItem.getItemId())).body(createdItem);
    }

    @GetMapping
    public ResponseEntity<List<MenuItemResponseDTO>> getAll() {
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(menuItemService.getMenuItemById(id));
    }

}
