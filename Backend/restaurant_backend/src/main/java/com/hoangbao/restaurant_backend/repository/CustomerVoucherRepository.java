package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.CustomerVoucher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerVoucherRepository extends JpaRepository<CustomerVoucher, Integer> {
}
