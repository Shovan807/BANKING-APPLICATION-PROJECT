package com.skillme_intern.Banking.app.ServiceImp;

import com.skillme_intern.Banking.app.Entity.Account;
import com.skillme_intern.Banking.app.Entity.Transaction;
import com.skillme_intern.Banking.app.Repository.AccountRepo;
import com.skillme_intern.Banking.app.Service.AccountService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AccountServiceImp implements AccountService {

    private final AccountRepo accountRepo;

    public AccountServiceImp(AccountRepo accountRepo) {
        this.accountRepo = accountRepo;
    }

    @Override
    public boolean createAcc(Account account) {
        if (account == null) {
            return false;
        }

        if (account.getName() == null || account.getName().isBlank()) {
            return false;
        }

        if (account.getBalance() < 0 || !Double.isFinite(account.getBalance())) {
            return false;
        }

        // accountId is auto-generated
        accountRepo.save(account);
        return true;
    }

    private void addTransaction(Account account, String type, double amount) {
        Transaction transaction = new Transaction();
        transaction.setType(type);
        transaction.setAmount(amount);
        account.addTransaction(transaction);
    }

    @Override
    public boolean deposit(Long accountId, double amount) {
        if (accountId == null || amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        Optional<Account> optionalAccount = accountRepo.findById(accountId);
        if (optionalAccount.isEmpty()) {
            return false;
        }

        Account account = optionalAccount.get();
        double newBalance = account.getBalance() + amount;

        if (!Double.isFinite(newBalance)) {
            return false;
        }

        account.setBalance(newBalance);
        addTransaction(account, "DEPOSIT", amount);
        accountRepo.save(account);

        return true;
    }

    @Override
    public boolean withdraw(Long accountId, double amount) {
        if (accountId == null || amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        Optional<Account> optionalAccount = accountRepo.findById(accountId);
        if (optionalAccount.isEmpty()) {
            return false;
        }

        Account account = optionalAccount.get();
        if (account.getBalance() < amount) {
            return false;
        }

        account.setBalance(account.getBalance() - amount);
        addTransaction(account, "WITHDRAWAL", amount);
        accountRepo.save(account);

        return true;
    }

    @Override
    @Transactional
    public boolean transfer(Long fromAccountId, Long toAccountId, double amount) {
        if (fromAccountId == null || toAccountId == null ||
                fromAccountId.equals(toAccountId) ||
                amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        Optional<Account> senderOptional = accountRepo.findById(fromAccountId);
        Optional<Account> receiverOptional = accountRepo.findById(toAccountId);

        if (senderOptional.isEmpty() || receiverOptional.isEmpty()) {
            return false;
        }

        Account sender = senderOptional.get();
        Account receiver = receiverOptional.get();

        if (sender.getBalance() < amount) {
            return false;
        }

        double newReceiverBalance = receiver.getBalance() + amount;
        if (!Double.isFinite(newReceiverBalance)) {
            return false;
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(newReceiverBalance);

        addTransaction(sender, "TRANSFER_OUT", amount);
        addTransaction(receiver, "TRANSFER_IN", amount);

        accountRepo.save(sender);
        accountRepo.save(receiver);

        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<List<Transaction>> getTransactions(Long id) {
        return accountRepo.findById(id)
                .map(account -> new ArrayList<>(account.getTransactionList()));
    }
}