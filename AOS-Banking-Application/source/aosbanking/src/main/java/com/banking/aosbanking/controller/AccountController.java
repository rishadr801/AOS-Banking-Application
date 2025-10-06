package com.banking.aosbanking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.banking.aosbanking.dto.AccountRequest;
import com.banking.aosbanking.dto.AccountResponse;
import com.banking.aosbanking.dto.BalanceResponse;
import com.banking.aosbanking.dto.TransactionRequest;
import com.banking.aosbanking.dto.TransactionResponse;
import com.banking.aosbanking.dto.TransactionStatementResponse;
import com.banking.aosbanking.model.Account;
import com.banking.aosbanking.service.AccountService;
import com.banking.aosbanking.service.TransactionService;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    @Autowired
    private AccountService accountService;

    
    @Autowired
    private TransactionService transactionService;

    // Create new account
    @PostMapping
    public AccountResponse createAccount(@RequestBody AccountRequest request) {
        return accountService.createAccount(request);
    }

    // Fetch all accounts
    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @DeleteMapping("/{accountNumber}")
    public AccountResponse closeAccount(@PathVariable String accountNumber) {
        return accountService.closeAccount(accountNumber);
    }

        // Get balance
    @GetMapping("/{id}/balance")
    public BalanceResponse getBalance(@PathVariable String id) {
        return accountService.getBalance(id);
    }

    // Deposit / Withdraw
    @PostMapping("/{id}/transactions")
    public TransactionResponse doTransaction(@PathVariable String id,
                                             @RequestBody TransactionRequest request) {
        return transactionService.processTransaction(id, request);
    }

    // Get Statement
    @GetMapping("/{id}/transactions")
    public TransactionStatementResponse getStatement(@PathVariable String id) {
        return transactionService.getTransactions(id);
    }
}
