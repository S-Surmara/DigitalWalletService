package org.example;


import org.example.Model.Account;
import org.example.Model.PaymentMethod;
import org.example.Model.Transaction;
import org.example.Model.User;
import org.example.enums.Currency;
import org.example.exception.AccountNotFoundException;
import org.example.exception.UserNotFoundException;
import org.example.service.TransactionService;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class DigitalWallet {
    private static DigitalWallet instance;

    private final Map<String, User> users;
    private final Map<String, Account> accounts;
    private final Map<String, List<PaymentMethod>> paymentMethods;
    private final TransactionService transactionService;

    private DigitalWallet() {
        this.users = new ConcurrentHashMap<>();
        this.accounts = new ConcurrentHashMap<>();
        this.paymentMethods = new ConcurrentHashMap<>();
        this.transactionService = new TransactionService();
    }

    public static synchronized DigitalWallet getInstance() {
        if (instance == null) instance = new DigitalWallet();
        return instance;
    }

    public User createUser(String name, String email, String passwordHash) {
        String userId = UUID.randomUUID().toString();
        User user = new User(userId, name, email, passwordHash);
        users.put(userId, user);
        paymentMethods.put(userId, new ArrayList<>());
        return user;
    }

    public Account createAccount(String userId, Currency currency, double initialBalance) {
        User user = getUser(userId);
        String accountId = UUID.randomUUID().toString();
        String accountNumber = "AC" + System.currentTimeMillis();
        Account account = new Account(accountId, accountNumber, user, currency, initialBalance);
        user.addAccount(account);
        accounts.put(accountId, account);
        return account;
    }

    public void addPaymentMethod(String userId, PaymentMethod method) {
        getUser(userId);
        paymentMethods.get(userId).add(method);
    }

    public void removePaymentMethod(String userId, String methodId) {
        paymentMethods.getOrDefault(userId, Collections.emptyList())
                .removeIf(m -> m.getMethodId().equals(methodId));
    }

    public Transaction deposit(String accountId, double amount, Currency currency) {
        return transactionService.deposit(getAccount(accountId), amount, currency);
    }

    public Transaction withdraw(String accountId, double amount, Currency currency) {
        return transactionService.withdraw(getAccount(accountId), amount, currency);
    }

    public Transaction transfer(String sourceId, String destinationId, double amount, Currency currency) {
        return transactionService.transfer(getAccount(sourceId), getAccount(destinationId), amount, currency);
    }

    public List<Transaction> getTransactionHistory(String accountId) {
        return getAccount(accountId).getTransactions();
    }

    private User getUser(String userId) {
        User user = users.get(userId);
        if (user == null) throw new UserNotFoundException("User not found: " + userId);
        return user;
    }

    private Account getAccount(String accountId) {
        Account account = accounts.get(accountId);
        if (account == null) throw new AccountNotFoundException("Account not found: " + accountId);
        return account;
    }
}

