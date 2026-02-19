package org.example.state;


import org.example.Model.Transaction;
import org.example.enums.TransactionStatus;

public class FailedState implements TransactionState {

    @Override
    public void onSuccess(Transaction txn) {
        System.out.println("[STATE] Cannot succeed a FAILED transaction.");
    }

    @Override
    public void onFailure(Transaction txn, String reason) {
        System.out.println("[STATE] Transaction already FAILED.");
    }

    @Override
    public void onRollback(Transaction txn) {
        System.out.println("[STATE] " + txn.getTransactionId() + ": FAILED → ROLLED_BACK");
        txn.setStatus(TransactionStatus.ROLLED_BACK);
        txn.setState(new RolledBackState());
    }

    @Override
    public String getStateName() { return "FAILED"; }
}
