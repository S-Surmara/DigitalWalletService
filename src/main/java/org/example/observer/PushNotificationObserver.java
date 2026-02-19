package org.example.observer;


import org.example.Model.Transaction;
import org.example.Model.User;

public class PushNotificationObserver implements TransactionObserver {

    @Override
    public void onTransactionSuccess(User user, Transaction transaction) {
        System.out.println("[PUSH] 🔔 " + user.getName() +
                ": Your " + transaction.getType() +
                " of ₹" + transaction.getAmount() + " was successful!");
    }

    @Override
    public void onTransactionFailure(User user, Transaction transaction, String reason) {
        System.out.println("[PUSH] ⚠️ " + user.getName() +
                ": Transaction failed — " + reason);
    }
}

