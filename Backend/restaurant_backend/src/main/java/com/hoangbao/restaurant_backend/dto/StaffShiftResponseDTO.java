package com.hoangbao.restaurant_backend.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class StaffShiftResponseDTO {
    private Integer staffShiftId;
    private String staffName;
    private String shiftName;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate workDate;
    private Boolean isPresent;
}