package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {

    @Query("SELECT od FROM OrderDetail od JOIN FETCH od.order o JOIN FETCH od.item i JOIN FETCH od.addedByStaff s")
    List<OrderDetail> findAllWithDetails();
}
