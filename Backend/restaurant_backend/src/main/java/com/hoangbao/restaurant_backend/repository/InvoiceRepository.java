package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {
    @Query("SELECT DISTINCT i FROM Invoice i LEFT JOIN FETCH i.order o LEFT JOIN FETCH i.payments")
    List<Invoice> findAllWithPayments();

    @Query("SELECT i FROM Invoice i LEFT JOIN FETCH i.order o LEFT JOIN FETCH i.payments WHERE i.invoiceId = :id")
    Optional<Invoice> findByIdWithPayments(@Param("id") Integer id);
}
