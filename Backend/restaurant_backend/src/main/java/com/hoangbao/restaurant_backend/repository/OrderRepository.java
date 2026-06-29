package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
