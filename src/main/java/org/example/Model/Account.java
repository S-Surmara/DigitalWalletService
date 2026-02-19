package org.example.Model;

import org.example.enums.Currency;
import org.example.exception.InsufficientFundsException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class Account {
    private final String accountId;
    private final String accountNumber;
    private final User user;
    private final Currency currency;
    private double balance;
    private final List<Transaction> transactions;
    private final ReentrantLock lock;

    public Account(String accountId, String accountNumber, User user, Currency currency, double initialBalance) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.user = user;
        this.currency = currency;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        this.lock = new ReentrantLock();
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        lock.lock();
        try { balance += amount; }
        finally { lock.unlock(); }
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
        lock.lock();
        try {
            if (balance < amount) throw new InsufficientFundsException("Insufficient funds in: " + accountId);
            balance -= amount;
        } finally { lock.unlock(); }
    }

    public void addTransaction(Transaction transaction) { transactions.add(transaction); }
    public ReentrantLock getLock() { return lock; }
    public String getAccountId() { return accountId; }
    public String getAccountNumber() { return accountNumber; }
    public User getUser() { return user; }
    public Currency getCurrency() { return currency; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() { return Collections.unmodifiableList(transactions); }
}

