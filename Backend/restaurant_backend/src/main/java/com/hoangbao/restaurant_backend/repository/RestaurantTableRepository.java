package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantTableRepository extends JpaRepository<RestaurantTable, Integer> {
}
