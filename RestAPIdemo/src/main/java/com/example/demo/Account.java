package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "accounts")
public abstract class Account implements Transactable {
    @Id
    private String id;
    private String owner;
    private double balance;
    private List<String> transactionHistory;

    protected Account() {
        this.transactionHistory = new ArrayList<>();
    }

    public Account(String owner) {
        this.owner = owner;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
    }

    public Account(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Initial deposit: $" + initialBalance);
    }

    public abstract String getAccountType();

    public List<String> getTransactionHistory() { 
    return transactionHistory; 
}

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: $" + amount);
    }

    public void deposit(double amount, String note) {
        balance += amount;
        transactionHistory.add("Deposited: $" + amount + " (" + note + ")");
    }

    public void withdraw(double amount) {
        balance -= amount;
        transactionHistory.add("Withdrew: $" + amount);
    }

    public void printStatement() {
        System.out.println("Transaction history for " + owner + ":");
        for (String entry : transactionHistory) {
            System.out.println("  - " + entry);
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getBalance() { return balance; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    protected void setBalance(double balance) { this.balance = balance; }
}