package com.hoangbao.restaurant_backend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CreateStaffShiftRequestDTO {
    private Integer accountId;
    private Integer shiftId;
    private LocalDate workDate;
    private Boolean isPresent;
}