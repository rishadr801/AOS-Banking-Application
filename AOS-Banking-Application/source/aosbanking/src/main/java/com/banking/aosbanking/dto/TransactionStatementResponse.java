package com.banking.aosbanking.dto;

import com.banking.aosbanking.model.Transaction;
import java.util.List;

public class TransactionStatementResponse {
    private boolean success;
    private String message;
    private String accountNumber;
    private List<Transaction> transactions;

    public TransactionStatementResponse(boolean success, String message, String accountNumber,
            List<Transaction> transactions) {
        this.success = success;
        this.message = message;
        this.accountNumber = accountNumber;
        this.transactions = transactions;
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

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    // Getters & Setters

}
