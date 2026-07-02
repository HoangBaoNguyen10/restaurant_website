package com.hoangbao.restaurant_backend.controller;

import com.hoangbao.restaurant_backend.dto.AccountResponseDTO;
import com.hoangbao.restaurant_backend.dto.CreateAccountRequestDTO;
import com.hoangbao.restaurant_backend.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService accountService;

    // Constructor Injection: Best practice
    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // TODO: Thêm xử lý ngoại lệ và phân quyền (ví dụ: chỉ Admin được xem tất cả)

    @PostMapping
    public ResponseEntity<AccountResponseDTO> createAccount(@RequestBody CreateAccountRequestDTO requestDTO) {
        AccountResponseDTO createdAccount = accountService.createAccount(requestDTO);
        // Trả về 201 Created cùng với URI của tài nguyên mới và thông tin tài khoản đã
        // tạo
        return ResponseEntity.created(URI.create("/api/v1/accounts/" + createdAccount.getAccountId()))
                .body(createdAccount);
    }

    @GetMapping
    public ResponseEntity<List<AccountResponseDTO>> getAll() {
        return ResponseEntity.ok(accountService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(accountService.getById(id));
    }

}
