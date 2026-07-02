package com.hoangbao.restaurant_backend.dto;

import com.hoangbao.restaurant_backend.enums.Position;
import com.hoangbao.restaurant_backend.enums.Role;
import lombok.Data;

import java.time.LocalDate;

// DTO để nhận yêu cầu tạo tài khoản mới từ client
@Data
public class CreateAccountRequestDTO {
    private String phone;
    private String email;
    private String password;
    private Role role;
    private String fullName; // Cần thiết để tạo CustomerProfile hoặc StaffProfile tương ứng
    private Position position; // Thêm cho Staff
    private LocalDate hireDate; // Thêm cho Staff
}