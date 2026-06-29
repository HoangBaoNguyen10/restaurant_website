package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.PointHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PointHistoryRepository extends JpaRepository<PointHistory, Integer> {
}
