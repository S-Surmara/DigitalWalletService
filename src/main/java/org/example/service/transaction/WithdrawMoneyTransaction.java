package org.example.service.transaction;


import org.example.Model.Account;
import org.example.Model.Transaction;
import org.example.enums.Currency;
import org.example.enums.TransactionType;
import org.example.exception.InsufficientFundsException;
import org.example.service.CurrencyConverter;

import java.util.UUID;

public class WithdrawMoneyTransaction extends AbstractTransaction {

    private final Account source;
    private final double amount;
    private final Currency currency;

    public WithdrawMoneyTransaction(Account source, double amount, Currency currency) {
        this.source = source;
        this.amount = amount;
        this.currency = currency;
    }

    @Override
    protected Transaction createTransactionRecord() {
        return new Transaction(UUID.randomUUID().toString(), source, null,
                amount, currency, TransactionType.WITHDRAWAL);
    }

    @Override
    protected void validate(Transaction txn) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
        double convertedAmount = CurrencyConverter.convert(amount, currency, source.getCurrency());
        if (source.getBalance() < convertedAmount)
            throw new InsufficientFundsException("Insufficient funds for withdrawal in: " + source.getAccountId());
    }

    @Override
    protected void debit(Transaction txn) {
        double convertedAmount = CurrencyConverter.convert(amount, currency, source.getCurrency());
        source.withdraw(convertedAmount);
        source.addTransaction(txn);
    }

    @Override
    protected void credit(Transaction txn) {
        // No credit for withdrawal — funds go to external bank account
    }
}

