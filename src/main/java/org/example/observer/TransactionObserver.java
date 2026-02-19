package org.example.observer;


import org.example.Model.Transaction;
import org.example.Model.User;

public interface TransactionObserver {
    void onTransactionSuccess(User user, Transaction transaction);
    void onTransactionFailure(User user, Transaction transaction, String reason);
}

