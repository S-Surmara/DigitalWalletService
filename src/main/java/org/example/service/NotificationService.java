package org.example.service;


import org.example.Model.Transaction;
import org.example.Model.User;

public class NotificationService {
    private static NotificationService instance;

    private NotificationService() {}

    public static synchronized NotificationService getInstance() {
        if (instance == null) instance = new NotificationService();
        return instance;
    }

    public void notifyTransactionSuccess(User user, Transaction transaction) {
        System.out.println("[NOTIFICATION] " + user.getName() + ": Txn " +
                transaction.getTransactionId() + " of " +
                transaction.getAmount() + " " + transaction.getCurrency() + " SUCCESS.");
    }

    public void notifyTransactionFailure(User user, Transaction transaction, String reason) {
        System.out.println("[NOTIFICATION] " + user.getName() + ": Txn " +
                transaction.getTransactionId() + " FAILED. Reason: " + reason);
    }
}

