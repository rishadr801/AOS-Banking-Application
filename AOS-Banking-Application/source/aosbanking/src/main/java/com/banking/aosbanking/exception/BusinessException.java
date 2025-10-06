package com.banking.aosbanking.exception;

/**
 * Custom exception to handle business logic violations.
 * Example: duplicate account, invalid request, etc.
 */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
