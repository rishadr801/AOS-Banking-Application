package com.banking.aosbanking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.banking.aosbanking.model.Account;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    boolean existsByAccountNumber(String accountNumber);

    Optional<Account> findByAccountNumber(String accountNumber);
}
