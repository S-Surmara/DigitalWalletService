package org.example.state;


import org.example.Model.Transaction;

public interface TransactionState {
    void onSuccess(Transaction txn);
    void onFailure(Transaction txn, String reason);
    void onRollback(Transaction txn);
    String getStateName();
}

