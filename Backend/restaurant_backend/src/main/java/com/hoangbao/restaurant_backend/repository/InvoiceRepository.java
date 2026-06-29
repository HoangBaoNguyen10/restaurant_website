package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {
}
