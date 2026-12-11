package com.skillme_intern.Banking.app.Service;

import com.skillme_intern.Banking.app.Entity.Account;
import com.skillme_intern.Banking.app.Entity.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface AccountService {

    boolean createAcc(Account account);

    boolean deposit(Long accountId, double amount);

    boolean withdraw(Long accountId, double amount);

    boolean transfer(Long fromAccountId, Long toAccountId, double amount);

    Optional<List<Transaction>> getTransactions(Long id);
}