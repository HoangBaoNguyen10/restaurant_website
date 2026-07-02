package com.hoangbao.restaurant_backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class CreateOrderRequestDTO {
    private Integer customerAccountId; // ID khách hàng thân thiết, có thể null
    private Integer staffAccountId; // ID nhân viên tạo đơn, NOT NULL
    private Integer tableId;
    private Integer guestCount;
    private String specialRequest;
    private List<OrderItemRequestDTO> items;

    // Lớp con để định nghĩa mỗi món hàng trong yêu cầu
    @Data
    public static class OrderItemRequestDTO {
        private Integer itemId;
        private Integer quantity;
    }
}