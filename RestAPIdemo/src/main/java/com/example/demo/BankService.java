package com.example.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class BankService {
    private Map<String, String> credentials = new HashMap<>();
    private Map<String, Account> accounts = new HashMap<>();

    public BankService() {
        credentials.put("admin", "admin123");
        credentials.put("user1", "pass1");
        credentials.put("user2", "pass2");
        accounts.put("user1", new SavingsAccount("user1", 500.0));
        accounts.put("user2", new SavingsAccount("user2", 200.0));
    }

    public boolean validateLogin(String username, String password) {
        return credentials.containsKey(username) && credentials.get(username).equals(password);
    }

    public Account getAccount(String username) {
        return accounts.get(username);
    }

    public Map<String, Account> getAllAccounts() {
        return accounts;
    }
}