package com.banking.aosbanking.dto;

import java.math.BigDecimal;

public class BalanceResponse {
    private boolean success;
    private String message;
    private String accountNumber;
    private BigDecimal balance;

    public BalanceResponse() {}

    public BalanceResponse(boolean success, String message, String accountNumber, BigDecimal balance) {
        this.success = success;
        this.message = message;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getters & Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
