package com.banking.aosbanking.repository;

import com.banking.aosbanking.model.Account;
import com.banking.aosbanking.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccount(Account account);

    List<Transaction> findByAccountNumber(String accountNumber);

}
