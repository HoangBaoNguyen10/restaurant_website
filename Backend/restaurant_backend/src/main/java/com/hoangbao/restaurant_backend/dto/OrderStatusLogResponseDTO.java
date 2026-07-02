package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.OrderStatusLogType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderStatusLogResponseDTO {
    private Integer logId;
    private Integer orderId;
    private OrderStatusLogType status;
    private LocalDateTime updatedAt;
    private String updatedByStaffName;
    private String note;
}