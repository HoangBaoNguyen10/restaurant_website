package com.hoangbao.restaurant_backend.service;

import com.hoangbao.restaurant_backend.dto.AccountResponseDTO;
import com.hoangbao.restaurant_backend.dto.CreateAccountRequestDTO;

import java.util.List;

public interface AccountService {
    AccountResponseDTO createAccount(CreateAccountRequestDTO requestDTO);

    List<AccountResponseDTO> getAll();

    AccountResponseDTO getById(Integer id);
}