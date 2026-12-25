package com.lyraintelligence.sentinel.service;

import com.lyraintelligence.sentinel.domain.entity.Account;
import com.lyraintelligence.sentinel.domain.enums.AccountStatus;
import com.lyraintelligence.sentinel.dto.CreateAccountRequest;
import com.lyraintelligence.sentinel.exception.AccountNotFoundException;
import com.lyraintelligence.sentinel.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public Account createAccount(CreateAccountRequest request) {
        Account account = new Account(
                request.accountNumber(),
                request.initialBalance(),
                request.ownerName(),
                request.dailyLimit(),
                AccountStatus.ACTIVE
        );
        return accountRepository.save(account);
    }

    @Transactional(readOnly = true)
    public Account getAccountByNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
    }
}