package com.banking.aosbanking.dto;

import java.math.BigDecimal;

public class TransactionRequest {
    private String accountNumber;   // Target account
    private String type;            // "DEPOSIT" or "WITHDRAW"
    private BigDecimal amount;      // Transaction amount
    private String description;     // Optional remarks

    public TransactionRequest() {
    }

    public TransactionRequest(String accountNumber, String type, BigDecimal amount, String description) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    // Getters & Setters
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
