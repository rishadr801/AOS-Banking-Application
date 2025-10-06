package com.banking.aosbanking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import com.banking.aosbanking.dto.AccountRequest;
import com.banking.aosbanking.dto.AccountResponse;
import com.banking.aosbanking.dto.BalanceResponse;
import com.banking.aosbanking.exception.BusinessException;
import com.banking.aosbanking.model.Account;
import com.banking.aosbanking.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    /**
     * Create new account with validation and unique account number.
     */
    public AccountResponse createAccount(AccountRequest request) {
        // Validate request
        String validationError = validateRequest(request);
        if (validationError != null) {
            throw new BusinessException(validationError);
        }

        // Create empty account (without account number yet)
        String accountNumber = generateUniqueAccountNumber();

        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setAccountType(request.getAccountType());
        account.setName(request.getName());
        account.setMobile(request.getMobile());
        account.setBalance(BigDecimal.ZERO);
        account.setStatus("ACTIVE");

        accountRepository.save(account);

        return new AccountResponse(accountNumber, true, "Account created successfully");
    }

    /**
     * Encapsulated method to validate input request.
     */
    private String validateRequest(AccountRequest request) {
        if (request.getName() == null || request.getName().isEmpty()) {
            return "Name cannot be empty";
        }
        if (request.getMobile() == null || request.getMobile().isEmpty()) {
            return "Mobile number cannot be empty";
        }
        if (request.getAccountType() == null || request.getAccountType().isEmpty()) {
            return "Account type is required";
        }
        return null; // valid
    }

    /**
     * Generate a unique 5-digit account number (avoid duplicates).
     */
    private String generateUniqueAccountNumber() {
        String accountNumber;
        int attempts = 0;
        do {
            accountNumber = String.valueOf(10000 + new Random().nextInt(90000));
            attempts++;
            if (attempts > 10) {
                throw new BusinessException("Unable to generate unique account number. Try again later.");
            }
        } while (accountRepository.existsByAccountNumber(accountNumber));
        return accountNumber;
    }

    /**
     * Get all accounts.
     */
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    /**
     * Close an account (soft delete).
     */
    public AccountResponse closeAccount(String accountNumber) {
        Optional<Account> optionalAccount = accountRepository.findByAccountNumber(accountNumber);

        if (optionalAccount.isEmpty()) {
            throw new BusinessException("Account not found");
        }

        Account account = optionalAccount.get();

        if ("CLOSED".equalsIgnoreCase(account.getStatus())) {
            throw new BusinessException("Account already closed");
        }

        account.setStatus("CLOSED");
        accountRepository.save(account);

        return new AccountResponse(account.getAccountNumber(), true, "Account closed successfully");
    }

    public BalanceResponse getBalance(String accountNumber) {
        Optional<Account> optionalAccount = accountRepository.findByAccountNumber(accountNumber);

        if (optionalAccount.isEmpty()) {
            return new BalanceResponse(false, "Account not found", accountNumber, BigDecimal.ZERO);
        }

        Account acc = optionalAccount.get();
        if (!"ACTIVE".equalsIgnoreCase(acc.getStatus())) {
            return new BalanceResponse(false, "Account is closed", accountNumber, acc.getBalance());
        }

        return new BalanceResponse(true, "Balance fetched successfully", accountNumber, acc.getBalance());
    }
}
