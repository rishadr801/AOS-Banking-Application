package com.banking.aosbanking.exception;

import com.banking.aosbanking.dto.AccountResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Global exception handler for business and system errors.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public AccountResponse handleBusinessException(BusinessException ex) {
        return new AccountResponse(null, false, ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public AccountResponse handleGeneralException(Exception ex) {
        return new AccountResponse(null, false, "Internal error: " + ex.getMessage());
    }
}
