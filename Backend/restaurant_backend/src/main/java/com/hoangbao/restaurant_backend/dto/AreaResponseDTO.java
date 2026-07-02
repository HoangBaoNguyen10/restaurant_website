package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.TableStatus;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class AreaResponseDTO {
    private Integer areaId;
    private String areaName;
    private BigDecimal surchargePercent;
    private List<SimpleTableDTO> tables;

    @Data
    public static class SimpleTableDTO {
        private Integer tableId;
        private String tableNumber;
        private Integer capacity;
        private TableStatus status;
    }
}