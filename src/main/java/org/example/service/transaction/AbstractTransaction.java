package org.example.service.transaction;


import org.example.Model.Transaction;
import org.example.Model.User;
import org.example.observer.TransactionEventPublisher;

public abstract class AbstractTransaction {

    // ✅ Now uses publisher instead of NotificationService directly
    protected final TransactionEventPublisher publisher;

    public AbstractTransaction() {
        this.publisher = TransactionEventPublisher.getInstance();
    }

    // Template Method — fixed workflow
    public final Transaction execute() {
        Transaction txn = createTransactionRecord();
        try {
            validate(txn);
            debit(txn);
            credit(txn);
            txn.succeed();
            notifySuccess(txn);   // broadcasts to all observers
        } catch (Exception e) {
            txn.fail(e.getMessage());
            notifyFailure(txn, e.getMessage());
            throw e;
        }
        return txn;
    }

    protected abstract Transaction createTransactionRecord();
    protected abstract void validate(Transaction txn);
    protected abstract void debit(Transaction txn);
    protected abstract void credit(Transaction txn);

    protected void notifySuccess(Transaction txn) {
        User user = txn.getSourceAccount() != null
                ? txn.getSourceAccount().getUser()
                : txn.getDestinationAccount().getUser();
        publisher.publishSuccess(user, txn);   // ✅ all observers notified
    }

    protected void notifyFailure(Transaction txn, String reason) {
        User user = txn.getSourceAccount() != null
                ? txn.getSourceAccount().getUser()
                : txn.getDestinationAccount().getUser();
        publisher.publishFailure(user, txn, reason);  // ✅ all observers notified
    }
}
