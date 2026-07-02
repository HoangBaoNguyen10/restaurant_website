package com.hoangbao.restaurant_backend.service.impl;

import com.hoangbao.restaurant_backend.dto.AccountResponseDTO;
import com.hoangbao.restaurant_backend.dto.CreateAccountRequestDTO;
import com.hoangbao.restaurant_backend.entity.Account;
import com.hoangbao.restaurant_backend.entity.CustomerProfile;
import com.hoangbao.restaurant_backend.entity.StaffProfile;
import com.hoangbao.restaurant_backend.enums.Role;
import com.hoangbao.restaurant_backend.exception.ResourceNotFoundException;
import com.hoangbao.restaurant_backend.repository.AccountRepository;
import com.hoangbao.restaurant_backend.repository.CustomerProfileRepository;
import com.hoangbao.restaurant_backend.repository.StaffProfileRepository;
import com.hoangbao.restaurant_backend.service.AccountService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerProfileRepository customerProfileRepository;
    private final StaffProfileRepository staffProfileRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountServiceImpl(AccountRepository accountRepository,
            CustomerProfileRepository customerProfileRepository,
            StaffProfileRepository staffProfileRepository,
            PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.customerProfileRepository = customerProfileRepository;
        this.staffProfileRepository = staffProfileRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public AccountResponseDTO createAccount(CreateAccountRequestDTO requestDTO) {
        if (accountRepository.existsByPhone(requestDTO.getPhone())) {
            throw new IllegalStateException("Phone number already exists");
        }
        if (requestDTO.getEmail() != null && !requestDTO.getEmail().isEmpty()
                && accountRepository.existsByEmail(requestDTO.getEmail())) {
            throw new IllegalStateException("Email already exists");
        }

        Account account = new Account();
        account.setPhone(requestDTO.getPhone());
        account.setEmail(requestDTO.getEmail());
        account.setPassword(passwordEncoder.encode(requestDTO.getPassword()));
        account.setRole(requestDTO.getRole());

        Account savedAccount = accountRepository.save(account);

        if (requestDTO.getRole() == Role.customer) {
            CustomerProfile customerProfile = new CustomerProfile();
            customerProfile.setAccount(savedAccount);
            customerProfile.setFullName(requestDTO.getFullName());
            customerProfileRepository.save(customerProfile);
        } else if (requestDTO.getRole() == Role.staff || requestDTO.getRole() == Role.admin) {
            StaffProfile staffProfile = new StaffProfile();
            staffProfile.setAccount(savedAccount);
            staffProfile.setFullName(requestDTO.getFullName());
            staffProfile.setPosition(requestDTO.getPosition());
            staffProfile.setHireDate(requestDTO.getHireDate());
            staffProfileRepository.save(staffProfile);
        }

        return mapToAccountResponseDTO(savedAccount);
    }

    @Override
    public List<AccountResponseDTO> getAll() {
        return accountRepository.findAll().stream().map(this::mapToAccountResponseDTO).collect(Collectors.toList());
    }

    @Override
    public AccountResponseDTO getById(Integer id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
        return mapToAccountResponseDTO(account);
    }

    private AccountResponseDTO mapToAccountResponseDTO(Account account) {
        AccountResponseDTO dto = new AccountResponseDTO();
        dto.setAccountId(account.getId());
        dto.setPhone(account.getPhone());
        dto.setEmail(account.getEmail());
        dto.setRole(account.getRole());
        dto.setIsActive(account.isActive());
        dto.setCreatedAt(account.getCreatedAt());
        return dto;
    }
}