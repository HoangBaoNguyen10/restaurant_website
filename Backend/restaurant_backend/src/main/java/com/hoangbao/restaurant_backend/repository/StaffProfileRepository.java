package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.StaffProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StaffProfileRepository extends JpaRepository<StaffProfile, Integer> {
}
