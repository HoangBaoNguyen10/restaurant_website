package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.OrderStatus;
import com.hoangbao.restaurant_backend.enums.OrderType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponseDTO {
    private Integer orderId;
    private String tableNumber;
    private OrderStatus status;
    private OrderType orderType;
    private Integer guestCount;
    private LocalDateTime createdAt;
    private List<OrderDetailResponseDTO> orderDetails;

    // Lớp con để hiển thị chi tiết từng món trong đơn hàng
    @Data
    public static class OrderDetailResponseDTO {
        private Integer detailId;
        private String itemName;
        private Integer quantity;
        private BigDecimal priceAtTime;
        private BigDecimal lineTotal; // Thành tiền (quantity * priceAtTime)
    }
}