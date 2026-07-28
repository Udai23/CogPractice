package com.example.demo;
public class SavingsAccount extends Account {
    private static final double MINIMUM_BALANCE = 100.0;

    public SavingsAccount() {
        super();
    }

    public SavingsAccount(String owner) {
        super(owner);
    }

    public SavingsAccount(String owner, double initialBalance) {
        super(owner, initialBalance);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount < MINIMUM_BALANCE) {
            System.out.println("Denied. Must maintain $" + MINIMUM_BALANCE + " minimum.");
        } else {
            super.withdraw(amount);
            System.out.println("Withdrawal successful. New balance: $" + getBalance());
        }
    }
}