package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    @Query("SELECT o FROM Order o LEFT JOIN FETCH o.orderDetails od LEFT JOIN FETCH od.item i WHERE o.orderId = :id")
    Optional<Order> findByIdWithDetails(@Param("id") Integer id);

    @Query("SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.orderDetails od LEFT JOIN FETCH od.item i")
    List<Order> findAllWithDetails();
}