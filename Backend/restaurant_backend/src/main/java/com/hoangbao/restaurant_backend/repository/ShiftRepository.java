package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Shift;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShiftRepository extends JpaRepository<Shift, Integer> {
}
