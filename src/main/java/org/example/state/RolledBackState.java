package org.example.state;


import org.example.Model.Transaction;

public class RolledBackState implements TransactionState {

    @Override
    public void onSuccess(Transaction txn) { System.out.println("[STATE] Transaction is ROLLED_BACK. No further transitions."); }

    @Override
    public void onFailure(Transaction txn, String reason) { System.out.println("[STATE] Transaction is ROLLED_BACK. No further transitions."); }

    @Override
    public void onRollback(Transaction txn) { System.out.println("[STATE] Already ROLLED_BACK."); }

    @Override
    public String getStateName() { return "ROLLED_BACK"; }
}

