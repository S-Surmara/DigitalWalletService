package org.example.Model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final String userId;
    private String name;
    private String email;
    private String passwordHash;
    private final List<Account> accounts;

    public User(String userId, String name, String email, String passwordHash) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.accounts = new ArrayList<>();
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public List<Account> getAccounts() { return accounts; }

    public void addAccount(Account account) { accounts.add(account); }

    @Override
    public String toString() {
        return "User{userId='" + userId + "', name='" + name + "', email='" + email + "'}";
    }
}

