package org.example.service.transaction;

import org.example.Model.Account;
import org.example.Model.Transaction;
import org.example.enums.Currency;
import org.example.enums.TransactionType;
import org.example.exception.InsufficientFundsException;
import org.example.service.CurrencyConverter;

import java.util.UUID;

public class SendMoneyTransaction extends AbstractTransaction {

    private final Account source;
    private final Account destination;
    private final double amount;
    private final Currency currency;

    public SendMoneyTransaction(Account source, Account destination, double amount, Currency currency) {
        this.source = source;
        this.destination = destination;
        this.amount = amount;
        this.currency = currency;
    }

    @Override
    protected Transaction createTransactionRecord() {
        return new Transaction(UUID.randomUUID().toString(), source, destination,
                amount, currency, TransactionType.TRANSFER);
    }

    @Override
    protected void validate(Transaction txn) {
        if (amount <= 0) throw new IllegalArgumentException("Transfer amount must be positive.");
        if (source.equals(destination)) throw new IllegalArgumentException("Source and destination cannot be the same.");
        double debitAmount = CurrencyConverter.convert(amount, currency, source.getCurrency());
        if (source.getBalance() < debitAmount)
            throw new InsufficientFundsException("Insufficient funds for transfer in: " + source.getAccountId());
    }

    @Override
    protected void debit(Transaction txn) {
        double debitAmount = CurrencyConverter.convert(amount, currency, source.getCurrency());
        source.withdraw(debitAmount);
        source.addTransaction(txn);
    }

    @Override
    protected void credit(Transaction txn) {
        double creditAmount = CurrencyConverter.convert(amount, currency, destination.getCurrency());
        destination.deposit(creditAmount);
        destination.addTransaction(txn);
    }
}

