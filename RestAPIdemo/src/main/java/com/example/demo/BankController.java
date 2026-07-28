package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/bank")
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

    @GetMapping("/{username}/balance")
    public String getBalance(@PathVariable String username) {
        Account account = bankService.getAccount(username);
        String status = account.getBalance() >= 0 ? "Good standing" : "Overdrawn";
        return "$" + account.getBalance() + " | " + status;
    }

    @PostMapping("/{username}/deposit")
    public String deposit(@PathVariable String username, @RequestBody Map<String, Double> body) {
        Account account = bankService.getAccount(username);
        account.deposit(body.get("amount"));
        return "Deposited $" + body.get("amount") + ". New balance: $" + account.getBalance();
    }

    @PostMapping("/{username}/withdraw")
    public String withdraw(@PathVariable String username, @RequestBody Map<String, Double> body) {
        Account account = bankService.getAccount(username);
        account.withdraw(body.get("amount"));
        return "New balance: $" + account.getBalance();
    }

    @GetMapping("/{username}/history")
    public List<String> getHistory(@PathVariable String username) {
        return bankService.getAccount(username).getTransactionHistory();
    }

    @GetMapping("/{username}/type")
    public String getAccountType(@PathVariable String username) {
        return bankService.getAccount(username).getAccountType();
    }

    @GetMapping("/all")
    public Map<String, Account> getAllAccounts() {
        return bankService.getAllAccounts();
    }
}
