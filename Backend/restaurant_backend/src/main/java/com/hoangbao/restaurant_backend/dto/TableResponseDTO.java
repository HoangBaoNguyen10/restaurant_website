package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.TableStatus;
import lombok.Data;

@Data
public class TableResponseDTO {
    private Integer tableId;
    private String tableNumber;
    private Integer capacity;
    private TableStatus status;
    private String areaName;
}