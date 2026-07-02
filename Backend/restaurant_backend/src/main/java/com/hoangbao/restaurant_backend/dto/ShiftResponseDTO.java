package com.hoangbao.restaurant_backend.dto;

import lombok.Data;
import java.time.LocalTime;

@Data
public class ShiftResponseDTO {
    private Integer shiftId;
    private String shiftName;
    private LocalTime startTime;
    private LocalTime endTime;
}