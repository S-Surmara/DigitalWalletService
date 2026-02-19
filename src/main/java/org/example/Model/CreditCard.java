package org.example.Model;

public class CreditCard extends PaymentMethod {
    private final String cardNumber;
    private final String cardHolderName;
    private final String expiryDate;
    private final double creditLimit;

    public CreditCard(String methodId, String ownerId, String cardNumber,
                      String cardHolderName, String expiryDate, double creditLimit) {
        super(methodId, ownerId);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
        this.creditLimit = creditLimit;
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount > creditLimit) {
            System.out.println("Credit limit exceeded.");
            return false;
        }
        System.out.println("Paid " + amount + " via Credit Card ending " +
                cardNumber.substring(cardNumber.length() - 4));
        return true;
    }

    @Override
    public String getMethodType() { return "CREDIT_CARD"; }
}

