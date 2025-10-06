package com.banking.aosbanking.dto;

public class AccountResponse {
    private String accountNumber;
    private boolean success;
    private String message;

    public AccountResponse(String accountNumber, boolean success, String message) {
        this.accountNumber = accountNumber;
        this.success = success;
        this.message = message;
    }

    // Getters & Setters
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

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
}
