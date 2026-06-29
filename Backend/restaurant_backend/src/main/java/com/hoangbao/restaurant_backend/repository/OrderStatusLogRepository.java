package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.OrderStatusLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderStatusLogRepository extends JpaRepository<OrderStatusLog, Integer> {
}
