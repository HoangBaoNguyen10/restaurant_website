package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.Position;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class StaffProfileResponseDTO {
    private Integer accountId;
    private String fullName;
    private Position position;
    private LocalDate hireDate;
    private BigDecimal salaryRate;
    private String phone;
    private String email;
}