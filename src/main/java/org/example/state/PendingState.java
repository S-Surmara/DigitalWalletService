package org.example.state;


import org.example.Model.Transaction;
import org.example.enums.TransactionStatus;

public class PendingState implements TransactionState {

    @Override
    public void onSuccess(Transaction txn) {
        System.out.println("[STATE] " + txn.getTransactionId() + ": PENDING → SUCCESS");
        txn.setStatus(TransactionStatus.SUCCESS);
        txn.setState(new SuccessState());
    }

    @Override
    public void onFailure(Transaction txn, String reason) {
        System.out.println("[STATE] " + txn.getTransactionId() + ": PENDING → FAILED. Reason: " + reason);
        txn.setStatus(TransactionStatus.FAILED);
        txn.setState(new FailedState());
    }

    @Override
    public void onRollback(Transaction txn) {
        System.out.println("[STATE] Cannot rollback a PENDING transaction.");
    }

    @Override
    public String getStateName() { return "PENDING"; }
}

