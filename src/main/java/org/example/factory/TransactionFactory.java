package org.example.factory;


import org.example.Model.Account;
import org.example.enums.Currency;
import org.example.enums.TransactionType;
import org.example.service.transaction.*;

public class TransactionFactory {

    public static AbstractTransaction create(TransactionType type, Account source,
                                             Account destination, double amount, Currency currency) {
        switch (type) {
            case DEPOSIT:
                return new AddMoneyTransaction(destination, amount, currency);
            case TRANSFER:
                return new SendMoneyTransaction(source, destination, amount, currency);
            case REFUND:
                return new RefundTransaction(source, destination, amount, currency);
            case WITHDRAWAL:
                return new WithdrawMoneyTransaction(source, amount, currency);
            default:
                throw new IllegalArgumentException("Unsupported transaction type: " + type);
        }
    }
}

