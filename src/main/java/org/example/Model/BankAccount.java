package org.example.Model;

public class BankAccount extends PaymentMethod {
    private final String bankName;
    private final String accountNumber;
    private final String ifscCode;

    public BankAccount(String methodId, String ownerId, String bankName,
                       String accountNumber, String ifscCode) {
        super(methodId, ownerId);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Paid " + amount + " via Bank Account at " + bankName);
        return true;
    }

    @Override
    public String getMethodType() { return "BANK_ACCOUNT"; }
}

