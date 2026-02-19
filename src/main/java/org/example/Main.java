package org.example;

import org.example.Model.Account;
import org.example.Model.BankAccount;
import org.example.Model.CreditCard;
import org.example.Model.User;
import org.example.enums.Currency;
import org.example.observer.EmailNotificationObserver;
import org.example.observer.PushNotificationObserver;
import org.example.observer.SmsNotificationObserver;
import org.example.observer.TransactionEventPublisher;



/*
*   https://www.lldcoding.com/design-lld-paytmphone-wallet-system-machine-coding
*
* */
public class Main {
    public static void main(String[] args) {

        DigitalWallet wallet = DigitalWallet.getInstance();

        User alice = wallet.createUser("Alice", "alice@example.com", "hashed_pw_alice");
        User bob = wallet.createUser("Bob", "bob@example.com", "hashed_pw_bob");

        Account aliceAcc = wallet.createAccount(alice.getUserId(), Currency.INR, 0);
        Account bobAcc = wallet.createAccount(bob.getUserId(), Currency.INR, 0);

        wallet.addPaymentMethod(alice.getUserId(),
                new CreditCard("CC001", alice.getUserId(), "4111111111111234", "Alice", "12/27", 100000));
        wallet.addPaymentMethod(bob.getUserId(),
                new BankAccount("BA001", bob.getUserId(), "HDFC Bank", "1234567890", "HDFC0001234"));

        // Register observers ONCE at startup — no other code changes needed
        TransactionEventPublisher publisher = TransactionEventPublisher.getInstance();
        publisher.subscribe(new EmailNotificationObserver());
        publisher.subscribe(new SmsNotificationObserver());
        publisher.subscribe(new PushNotificationObserver());


        wallet.deposit(aliceAcc.getAccountId(), 5000, Currency.INR);
        wallet.deposit(bobAcc.getAccountId(), 2000, Currency.INR);
        wallet.transfer(aliceAcc.getAccountId(), bobAcc.getAccountId(), 1500, Currency.INR);
        wallet.withdraw(bobAcc.getAccountId(), 500, Currency.INR);

        System.out.println("Alice Balance: " + aliceAcc.getBalance());
        System.out.println("Bob Balance: " + bobAcc.getBalance());

        wallet.getTransactionHistory(aliceAcc.getAccountId()).forEach(System.out::println);
    }
}