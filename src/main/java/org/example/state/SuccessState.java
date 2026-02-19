package org.example.state;


import org.example.Model.Transaction;
import org.example.enums.TransactionStatus;

public class SuccessState implements TransactionState {

    @Override
    public void onSuccess(Transaction txn) {
        System.out.println("[STATE] Transaction already SUCCESS.");
    }

    @Override
    public void onFailure(Transaction txn, String reason) {
        System.out.println("[STATE] Cannot fail an already SUCCESS transaction.");
    }

    @Override
    public void onRollback(Transaction txn) {
        System.out.println("[STATE] " + txn.getTransactionId() + ": SUCCESS → ROLLED_BACK");
        txn.setStatus(TransactionStatus.ROLLED_BACK);
        txn.setState(new RolledBackState());
    }

    @Override
    public String getStateName() { return "SUCCESS"; }
}

