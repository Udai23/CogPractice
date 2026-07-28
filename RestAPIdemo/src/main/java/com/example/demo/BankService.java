package com.example.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class BankService {
    private Map<String, String> credentials = new HashMap<>();
    private final AccountRepository accountRepository;

    public BankService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
        credentials.put("admin", "admin123");
        credentials.put("user1", "pass1");
        credentials.put("user2", "pass2");
    }

    @PostConstruct
    public void init() {
        if (accountRepository.count() == 0) {
            SavingsAccount a1 = new SavingsAccount("user1", 500.0);
            a1.setId("user1");
            accountRepository.save(a1);
            SavingsAccount a2 = new SavingsAccount("user2", 200.0);
            a2.setId("user2");
            accountRepository.save(a2);
        }
    }

    public boolean validateLogin(String username, String password) {
        return credentials.containsKey(username) && credentials.get(username).equals(password);
    }

    public Account getAccount(String username) {
        return accountRepository.findById(username).orElse(null);
    }

    public Map<String, Account> getAllAccounts() {
        Map<String, Account> map = new HashMap<>();
        accountRepository.findAll().forEach(a -> map.put(a.getId(), a));
        return map;
    }

    public void saveAccount(Account account) {
        accountRepository.save(account);
    }

    public boolean deleteAccount(String username) {
        if (!accountRepository.existsById(username)) return false;
        accountRepository.deleteById(username);
        credentials.remove(username);
        return true;
    }

    public boolean updateOwner(String username, String newOwner) {
        Account account = accountRepository.findById(username).orElse(null);
        if (account == null) return false;
        account.setOwner(newOwner);
        accountRepository.save(account);
        return true;
    }

    public void addAccount(String username, String password, double initialBalance) {
        credentials.put(username, password);
        SavingsAccount account = new SavingsAccount(username, initialBalance);
        account.setId(username);
        accountRepository.save(account);
    }
}
