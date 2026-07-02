package com.hoangbao.restaurant_backend.repository;

import com.hoangbao.restaurant_backend.entity.StaffShift;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface StaffShiftRepository extends JpaRepository<StaffShift, Integer> {
    boolean existsByAccountIdAndShiftIdAndWorkDate(Integer accountId, Integer shiftId, LocalDate workDate);
}
