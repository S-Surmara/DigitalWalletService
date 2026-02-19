package org.example.service.transaction;

import org.example.Model.Account;
import org.example.Model.Transaction;
import org.example.enums.Currency;
import org.example.enums.TransactionType;
import org.example.service.CurrencyConverter;

import java.util.UUID;

public class RefundTransaction extends AbstractTransaction {

    private final Account source;       // merchant/system refunding
    private final Account destination;  // user receiving refund
    private final double amount;
    private final Currency currency;

    public RefundTransaction(Account source, Account destination, double amount, Currency currency) {
        this.source = source;
        this.destination = destination;
        this.amount = amount;
        this.currency = currency;
    }

    @Override
    protected Transaction createTransactionRecord() {
        return new Transaction(UUID.randomUUID().toString(), source, destination,
                amount, currency, TransactionType.REFUND);
    }

    @Override
    protected void validate(Transaction txn) {
        if (amount <= 0) throw new IllegalArgumentException("Refund amount must be positive.");
    }

    @Override
    protected void debit(Transaction txn) {
        // Optionally debit from merchant account
        source.addTransaction(txn);
    }

    @Override
    protected void credit(Transaction txn) {
        double converted = CurrencyConverter.convert(amount, currency, destination.getCurrency());
        destination.deposit(converted);
        destination.addTransaction(txn);
    }
}

