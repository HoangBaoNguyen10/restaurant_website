package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    boolean existsByPhone(String phone);

    boolean existsByEmail(String email);
}