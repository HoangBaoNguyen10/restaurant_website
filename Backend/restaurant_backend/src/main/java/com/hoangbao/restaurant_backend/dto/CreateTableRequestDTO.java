package com.hoangbao.restaurant_backend.dto;

import lombok.Data;

@Data
public class CreateTableRequestDTO {
    private Integer areaId;
    private String tableNumber;
    private Integer capacity;
}