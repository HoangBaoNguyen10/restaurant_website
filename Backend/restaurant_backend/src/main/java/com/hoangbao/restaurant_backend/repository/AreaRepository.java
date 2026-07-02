package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Area;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AreaRepository extends JpaRepository<Area, Integer> {
    @Query("SELECT DISTINCT a FROM Area a LEFT JOIN FETCH a.restaurantTables")
    List<Area> findAllWithTables();
}