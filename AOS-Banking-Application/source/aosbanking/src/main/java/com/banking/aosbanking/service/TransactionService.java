package com.banking.aosbanking.service;

import com.banking.aosbanking.dto.TransactionRequest;
import com.banking.aosbanking.dto.TransactionResponse;
import com.banking.aosbanking.dto.TransactionStatementResponse;
import com.banking.aosbanking.exception.BusinessException;
import com.banking.aosbanking.model.Account;
import com.banking.aosbanking.model.Transaction;
import com.banking.aosbanking.repository.AccountRepository;
import com.banking.aosbanking.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    /**
     * Process deposit or withdrawal transaction
     */
    public TransactionResponse processTransaction(String accountNumber, TransactionRequest request) {
        Account account = getActiveAccount(accountNumber);

        BigDecimal newBalance = calculateNewBalance(account, request);

        // Update account balance
        account.setBalance(newBalance);
        accountRepository.save(account);

        // Save transaction record
        Transaction txn = new Transaction(
                account,
                account.getAccountNumber(),
                request.getType().toUpperCase(),
                request.getAmount(),
                newBalance,
                java.sql.Timestamp.valueOf(LocalDateTime.now()));
        transactionRepository.save(txn);

        // Prepare response DTO
        return new TransactionResponse(
                account.getAccountNumber(),
                true,
                request.getType().toUpperCase() + " successful",
                request.getType().toUpperCase(),
                request.getAmount(),
                newBalance,
                txn.getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime());
    }

    /**
     * Fetch all transactions (statement) for a given account
     */
    public TransactionStatementResponse getTransactions(String accountNumber) {
        Optional<Account> optionalAccount = accountRepository.findByAccountNumber(accountNumber);

        if (optionalAccount.isEmpty()) {
            return new TransactionStatementResponse(false, "Account not found", accountNumber, Collections.emptyList());
        }

        List<Transaction> transactions = transactionRepository.findByAccountNumber(accountNumber);

        if (transactions.isEmpty()) {
            return new TransactionStatementResponse(false, "No transactions found", accountNumber,
                    Collections.emptyList());
        }

        return new TransactionStatementResponse(true, "Transactions retrieved successfully", accountNumber,
                transactions);
    }

    /**
     * Get current balance of an account
     */
    public BigDecimal getBalance(String accountNumber) {
        Account account = getActiveAccount(accountNumber);
        return account.getBalance();
    }

    // ---------------- Private Helper Methods ----------------

    private Account getActiveAccount(String accountNumber) {
        Optional<Account> optionalAcc = accountRepository.findByAccountNumber(accountNumber);

        if (optionalAcc.isEmpty()) {
            throw new BusinessException("Account not found with number: " + accountNumber);
        }

        Account acc = optionalAcc.get();
        if (!"ACTIVE".equalsIgnoreCase(acc.getStatus())) {
            throw new BusinessException("Account is closed. Transactions not allowed.");
        }

        return acc;
    }

    private BigDecimal calculateNewBalance(Account account, TransactionRequest request) {
        BigDecimal balance = account.getBalance();

        switch (request.getType().toUpperCase()) {
            case "DEPOSIT":
                return balance.add(request.getAmount());

            case "WITHDRAW":
                if (request.getAmount().compareTo(balance) > 0) {
                    throw new BusinessException("Insufficient balance for withdrawal");
                }
                return balance.subtract(request.getAmount());

            default:
                throw new BusinessException("Invalid transaction type. Must be DEPOSIT or WITHDRAW.");
        }
    }
}
