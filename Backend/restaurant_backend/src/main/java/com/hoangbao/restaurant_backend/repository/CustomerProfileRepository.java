package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerProfileRepository extends JpaRepository<CustomerProfile, Integer> {
}
