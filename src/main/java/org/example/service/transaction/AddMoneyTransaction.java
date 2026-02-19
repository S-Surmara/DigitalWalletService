package org.example.service.transaction;


import org.example.Model.Account;
import org.example.Model.Transaction;
import org.example.enums.Currency;
import org.example.enums.TransactionType;
import org.example.service.CurrencyConverter;

import java.util.UUID;

public class AddMoneyTransaction extends AbstractTransaction {

    private final Account destination;
    private final double amount;
    private final Currency currency;

    public AddMoneyTransaction(Account destination, double amount, Currency currency) {
        this.destination = destination;
        this.amount = amount;
        this.currency = currency;
    }

    @Override
    protected Transaction createTransactionRecord() {
        return new Transaction(UUID.randomUUID().toString(), null, destination,
                amount, currency, TransactionType.DEPOSIT);
    }

    @Override
    protected void validate(Transaction txn) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
    }

    @Override
    protected void debit(Transaction txn) {
        // No debit for add money — funds come from external payment method
    }

    @Override
    protected void credit(Transaction txn) {
        double converted = CurrencyConverter.convert(amount, currency, destination.getCurrency());
        destination.deposit(converted);
        destination.addTransaction(txn);
    }
}

