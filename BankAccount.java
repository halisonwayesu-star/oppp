package com.mybank;

public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (balance < amount) {
            throw new InsufficientFundsException("Insufficient funds. Current balance: " + balance + ", requested: " + amount);
        }
        balance -= amount;
        System.out.println("Successfully withdrew " + amount + ". New balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }
}
