package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.Role;
import lombok.Data;

import java.time.LocalDateTime;

// DTO để trả về thông tin tài khoản một cách an toàn (không có mật khẩu)
@Data
public class AccountResponseDTO {
    private Integer accountId;
    private String phone;
    private String email;
    private Role role;
    private Boolean isActive;
    private LocalDateTime createdAt;
}