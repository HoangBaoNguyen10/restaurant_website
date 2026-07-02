package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.Position;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class UpdateStaffProfileRequestDTO {
    private String fullName;
    private Position position;
    private BigDecimal salaryRate;
}