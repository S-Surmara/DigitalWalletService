package org.example.Model;

public abstract class PaymentMethod {
    private final String methodId;
    private final String ownerId;

    public PaymentMethod(String methodId, String ownerId) {
        this.methodId = methodId;
        this.ownerId = ownerId;
    }

    public abstract boolean processPayment(double amount);
    public abstract String getMethodType();

    public String getMethodId() { return methodId; }
    public String getOwnerId() { return ownerId; }
}

