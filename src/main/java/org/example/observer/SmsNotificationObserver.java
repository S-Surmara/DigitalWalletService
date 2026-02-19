package org.example.observer;

import org.example.Model.Transaction;
import org.example.Model.User;

public class SmsNotificationObserver implements TransactionObserver {

    @Override
    public void onTransactionSuccess(User user, Transaction transaction) {
        System.out.println("[SMS] To: " + user.getName() +
                " | ₹" + transaction.getAmount() +
                " " + transaction.getType() + " successful. Txn ID: " +
                transaction.getTransactionId());
    }

    @Override
    public void onTransactionFailure(User user, Transaction transaction, String reason) {
        System.out.println("[SMS] To: " + user.getName() +
                " | Transaction FAILED: " + reason);
    }
}

