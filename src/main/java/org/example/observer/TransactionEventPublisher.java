package org.example.observer;


import org.example.Model.Transaction;
import org.example.Model.User;

import java.util.ArrayList;
import java.util.List;

public class TransactionEventPublisher {

    private static TransactionEventPublisher instance;
    private final List<TransactionObserver> observers;

    private TransactionEventPublisher() {
        this.observers = new ArrayList<>();
    }

    public static synchronized TransactionEventPublisher getInstance() {
        if (instance == null) instance = new TransactionEventPublisher();
        return instance;
    }

    // ✅ Subscribe
    public void subscribe(TransactionObserver observer) {
        observers.add(observer);
        System.out.println("[PUBLISHER] Observer registered: " + observer.getClass().getSimpleName());
    }

    // ✅ Unsubscribe
    public void unsubscribe(TransactionObserver observer) {
        observers.remove(observer);
        System.out.println("[PUBLISHER] Observer removed: " + observer.getClass().getSimpleName());
    }

    // ✅ Broadcast success to all observers
    public void publishSuccess(User user, Transaction transaction) {
        for (TransactionObserver observer : observers) {
            observer.onTransactionSuccess(user, transaction);
        }
    }

    // ✅ Broadcast failure to all observers
    public void publishFailure(User user, Transaction transaction, String reason) {
        for (TransactionObserver observer : observers) {
            observer.onTransactionFailure(user, transaction, reason);
        }
    }
}

