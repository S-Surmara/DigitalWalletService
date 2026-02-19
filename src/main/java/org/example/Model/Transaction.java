package org.example.Model;


import org.example.enums.Currency;
import org.example.enums.TransactionStatus;
import org.example.enums.TransactionType;
import org.example.state.PendingState;
import org.example.state.TransactionState;

import java.time.LocalDateTime;

public class Transaction {
    private final String transactionId;
    private final Account sourceAccount;
    private final Account destinationAccount;
    private final double amount;
    private final Currency currency;
    private final TransactionType type;
    private TransactionStatus status;
    private final LocalDateTime timestamp;

    // ✅ State pattern — tracks current lifecycle state
    private TransactionState state;

    public Transaction(String transactionId, Account sourceAccount, Account destinationAccount,
                       double amount, Currency currency, TransactionType type) {
        this.transactionId = transactionId;
        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.amount = amount;
        this.currency = currency;
        this.type = type;
        this.status = TransactionStatus.PENDING;
        this.timestamp = LocalDateTime.now();
        this.state = new PendingState();  // ✅ Always starts as PENDING
    }

    // ✅ State transition delegates — callers never set status directly
    public void succeed() {
        state.onSuccess(this);
    }

    public void fail(String reason) {
        state.onFailure(this, reason);
    }

    public void rollback() {
        state.onRollback(this);
    }

    // ✅ Only state classes call these setters internally
    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public void setState(TransactionState state) {
        this.state = state;
    }

    public String getTransactionId() { return transactionId; }
    public Account getSourceAccount() { return sourceAccount; }
    public Account getDestinationAccount() { return destinationAccount; }
    public double getAmount() { return amount; }
    public Currency getCurrency() { return currency; }
    public TransactionType getType() { return type; }
    public TransactionStatus getStatus() { return status; }
    public TransactionState getState() { return state; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "Transaction{id='" + transactionId + "', type=" + type +
                ", from=" + (sourceAccount != null ? sourceAccount.getAccountId() : "EXTERNAL") +
                ", to=" + (destinationAccount != null ? destinationAccount.getAccountId() : "EXTERNAL") +
                ", amount=" + amount + " " + currency +
                ", status=" + status + ", state=" + state.getStateName() +
                ", time=" + timestamp + "}";
    }
}
