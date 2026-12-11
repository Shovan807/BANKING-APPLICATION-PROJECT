package com.skillme_intern.Banking.app.Controller;

import com.skillme_intern.Banking.app.Entity.Account;
import com.skillme_intern.Banking.app.Entity.Transaction;
import com.skillme_intern.Banking.app.Repository.AccountRepo;
import com.skillme_intern.Banking.app.Service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;
    private final AccountRepo accountRepo;

    public AccountController(AccountService accountService, AccountRepo accountRepo) {
        this.accountService = accountService;
        this.accountRepo = accountRepo;
    }

    // POST
    @PostMapping
    public ResponseEntity<String> createAccount(@RequestBody Account account) {
        boolean saved = accountService.createAcc(account);
        if (!saved) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid account details");
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Account created successfully");
    }

    // GET
    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountRepo.findAll());
    }

    // GET
    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable Long id) {
        return accountRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // GET
    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable Long id) {
        System.out.println(id);
        return accountService.getTransactions(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());

    }

    // POST
    @PostMapping("/{id}/deposit")
    public ResponseEntity<String> deposit(@PathVariable Long id,
                                          @RequestBody AmountRequest request) {
        if (request == null || request.amount() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Deposit amount must be greater than zero");
        }
        if (accountRepo.findById(id).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Account not found");
        }

        boolean success = accountService.deposit(id, request.amount());
        if (!success) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Deposit failed");
        }
        return ResponseEntity.ok("Deposit successful");
    }

    // POST
    @PostMapping("/{id}/withdraw")
    public ResponseEntity<String> withdraw(@PathVariable Long id,
                                           @RequestBody AmountRequest request) {
        if (request == null || request.amount() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Withdrawal amount must be greater than zero");
        }
        if (accountRepo.findById(id).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Account not found");
        }

        boolean success = accountService.withdraw(id, request.amount());
        if (!success) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Insufficient balance or invalid withdrawal");
        }
        return ResponseEntity.ok("Withdrawal successful");
    }

    // POST
    @PostMapping("/{id}/transfer")
    public ResponseEntity<String> transfer(@PathVariable Long id,
                                           @RequestBody TransferRequest request) {
        if (request == null || request.toAccountId() == null || request.amount() <= 0) {
            // for checking

            System.out.println(request.toAccountId);
            System.out.println(request);
            System.out.println(request.amount);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid transfer request");
        }
        if (id.equals(request.toAccountId())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Cannot transfer to the same account");
        }
        if (accountRepo.findById(id).isEmpty() || accountRepo.findById(request.toAccountId()).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Sender or receiver account not found");
        }

        boolean success = accountService.transfer(id, request.toAccountId(), request.amount());
        if (!success) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Insufficient balance or transfer failed");
        }
        return ResponseEntity.ok("Transfer successful");
    }

    public record AmountRequest(double amount) {
    }

    public record TransferRequest(Long toAccountId, double amount) {

    }
}



