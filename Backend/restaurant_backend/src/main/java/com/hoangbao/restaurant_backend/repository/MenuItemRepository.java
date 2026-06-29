package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {
}
