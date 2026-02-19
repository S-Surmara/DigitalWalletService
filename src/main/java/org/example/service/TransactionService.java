package org.example.service;


import org.example.Model.Account;
import org.example.Model.Transaction;
import org.example.enums.Currency;
import org.example.enums.TransactionType;
import org.example.factory.TransactionFactory;
import org.example.service.transaction.AbstractTransaction;

public class TransactionService {

    public Transaction transfer(Account source, Account destination, double amount, Currency currency) {
        AbstractTransaction txn = TransactionFactory.create(TransactionType.TRANSFER, source, destination, amount, currency);
        return txn.execute();
    }

    public Transaction deposit(Account account, double amount, Currency currency) {
        AbstractTransaction txn = TransactionFactory.create(TransactionType.DEPOSIT, null, account, amount, currency);
        return txn.execute();
    }

    public Transaction withdraw(Account account, double amount, Currency currency) {
        AbstractTransaction txn = TransactionFactory.create(TransactionType.WITHDRAWAL, account, null, amount, currency);
        return txn.execute();
    }

    public Transaction refund(Account source, Account destination, double amount, Currency currency) {
        AbstractTransaction txn = TransactionFactory.create(TransactionType.REFUND, source, destination, amount, currency);
        return txn.execute();
    }
}
