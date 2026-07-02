package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.PointActionType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PointHistoryResponseDTO {
    private Integer historyId;
    private String customerName;
    private Integer orderId;
    private Integer pointsChanged;
    private PointActionType actionType;
    private String description;
    private LocalDateTime createdAt;
}