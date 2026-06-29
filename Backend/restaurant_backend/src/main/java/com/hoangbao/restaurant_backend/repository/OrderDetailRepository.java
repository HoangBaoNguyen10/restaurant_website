package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {
}
