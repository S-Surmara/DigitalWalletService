package org.example.observer;


import org.example.Model.Transaction;
import org.example.Model.User;

public class EmailNotificationObserver implements TransactionObserver {

    @Override
    public void onTransactionSuccess(User user, Transaction transaction) {
        System.out.println("[EMAIL] To: " + user.getEmail() +
                " | Txn " + transaction.getTransactionId() +
                " of " + transaction.getAmount() + " " + transaction.getCurrency() +
                " was SUCCESSFUL.");
    }

    @Override
    public void onTransactionFailure(User user, Transaction transaction, String reason) {
        System.out.println("[EMAIL] To: " + user.getEmail() +
                " | Txn " + transaction.getTransactionId() +
                " FAILED. Reason: " + reason);
    }
}

