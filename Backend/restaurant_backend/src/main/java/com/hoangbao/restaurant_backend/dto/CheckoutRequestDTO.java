package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.PaymentMethod;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class CheckoutRequestDTO {
    private Integer orderId;
    private PaymentMethod paymentMethod;
    private Integer customerVoucherId; // ID của voucher khách hàng sử dụng, có thể null
}