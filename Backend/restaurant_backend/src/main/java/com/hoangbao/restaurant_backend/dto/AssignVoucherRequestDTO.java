package com.hoangbao.restaurant_backend.dto;

import lombok.Data;

@Data
public class AssignVoucherRequestDTO {
    private Integer customerAccountId;
    private Integer voucherId;
}