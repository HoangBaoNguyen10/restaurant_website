package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Integer> {
}
