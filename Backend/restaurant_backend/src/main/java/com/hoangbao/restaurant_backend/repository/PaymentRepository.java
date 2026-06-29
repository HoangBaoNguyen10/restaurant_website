package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
}
