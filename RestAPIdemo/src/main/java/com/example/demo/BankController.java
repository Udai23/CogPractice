package com.example.demo;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bank")
@CrossOrigin(origins = "*")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        if (bankService.validateLogin(username, password)) {
            return "Login successful. Welcome, " + username + "!";
        }
        return "Invalid credentials.";
    }

    @GetMapping("/all")
    public Map<String, Account> getAllAccounts() {
        return bankService.getAllAccounts();
    }

    @GetMapping("/{username}/balance")
    public ResponseEntity<String> getBalance(@PathVariable String username) {
        Account account = bankService.getAccount(username);
        if (account == null) return ResponseEntity.notFound().build();
        String status = account.getBalance() >= 0 ? "Good standing" : "Overdrawn";
        return ResponseEntity.ok("$" + account.getBalance() + " | " + status);
    }

    @PostMapping("/{username}/deposit")
    public ResponseEntity<String> deposit(@PathVariable String username, @RequestBody Map<String, Double> body) {
        Account account = bankService.getAccount(username);
        if (account == null) return ResponseEntity.notFound().build();
        double amount = body.get("amount");
        account.deposit(amount);
        bankService.saveAccount(account);
        return ResponseEntity.ok("Deposited $" + amount + ". New balance: $" + account.getBalance());
    }

    @PostMapping("/{username}/withdraw")
    public ResponseEntity<String> withdraw(@PathVariable String username, @RequestBody Map<String, Double> body) {
        Account account = bankService.getAccount(username);
        if (account == null) return ResponseEntity.notFound().build();
        double before = account.getBalance();
        double amount = body.get("amount");
        account.withdraw(amount);
        if (account.getBalance() == before) {
            return ResponseEntity.badRequest().body("Withdrawal denied. Minimum balance constraint not met.");
        }
        bankService.saveAccount(account);
        return ResponseEntity.ok("Withdrew $" + amount + ". New balance: $" + account.getBalance());
    }

    @GetMapping("/{username}/history")
    public ResponseEntity<List<String>> getHistory(@PathVariable String username) {
        Account account = bankService.getAccount(username);
        if (account == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(account.getTransactionHistory());
    }

    @DeleteMapping("/{username}")
    public ResponseEntity<String> deleteAccount(@PathVariable String username) {
        if (!bankService.deleteAccount(username)) return ResponseEntity.notFound().build();
        return ResponseEntity.ok("Account for '" + username + "' deleted.");
    }

    @PutMapping("/{username}")
    public ResponseEntity<String> updateAccount(@PathVariable String username, @RequestBody Map<String, String> body) {
        String newOwner = body.get("owner");
        if (newOwner == null || newOwner.isBlank()) {
            return ResponseEntity.badRequest().body("'owner' field is required.");
        }
        if (!bankService.updateOwner(username, newOwner)) return ResponseEntity.notFound().build();
        return ResponseEntity.ok("Owner name updated to '" + newOwner + "' for account '" + username + "'.");
    }

    @PostMapping("/add")
    public ResponseEntity<String> addAccount(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        String balanceStr = body.get("initialBalance");
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            return ResponseEntity.badRequest().body("'username' and 'password' are required.");
        }
        if (bankService.getAccount(username) != null) {
            return ResponseEntity.badRequest().body("Account '" + username + "' already exists.");
        }
        double initialBalance = balanceStr != null ? Double.parseDouble(balanceStr) : 0.0;
        bankService.addAccount(username, password, initialBalance);
        return ResponseEntity.ok("Account created for '" + username + "' with balance $" + initialBalance);
    }
}
