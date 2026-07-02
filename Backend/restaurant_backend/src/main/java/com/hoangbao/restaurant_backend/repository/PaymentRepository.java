package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    @Query("SELECT p FROM Payment p JOIN FETCH p.invoice")
    List<Payment> findAllWithInvoice();
}
