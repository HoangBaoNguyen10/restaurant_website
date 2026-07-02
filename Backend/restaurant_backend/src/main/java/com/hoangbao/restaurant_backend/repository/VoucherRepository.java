package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Voucher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoucherRepository extends JpaRepository<Voucher, Integer> {
    boolean existsByCodeDiscount(String codeDiscount);
}
