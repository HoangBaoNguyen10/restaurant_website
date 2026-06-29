package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.AccountResponseDTO; // Giữ lại để tham khảo
// import com.hoangbao.restaurant_backend.service.AccountService;
import com.hoangbao.restaurant_backend.dto.CreateAccountRequestDTO; // Giữ lại để tham khảo
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    // private final AccountService accountService;

    // Constructor Injection: Best practice
    // @Autowired
    // public AccountController(AccountService accountService) {
    // this.accountService = accountService;
    // }

    // TODO: Thêm xử lý ngoại lệ và phân quyền (ví dụ: chỉ Admin được xem tất cả)

    @PostMapping
    public ResponseEntity<AccountResponseDTO> createAccount(@RequestBody CreateAccountRequestDTO requestDTO) {
        // TODO: Implement in service layer
        return ResponseEntity.status(201).build();
    }

    @GetMapping
    public ResponseEntity<List<AccountResponseDTO>> getAll() {
        return ResponseEntity.ok().build(); // Placeholder
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok().build(); // Placeholder
    }

}
