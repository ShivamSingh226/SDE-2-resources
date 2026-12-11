package Entities;

import Enums.PaymentStatus;

import java.util.UUID;

public class Payment {
    private final String paymentId;
    private final PaymentStatus paymentStatus;
    public Payment(PaymentStatus paymentStatus){
        this.paymentStatus = paymentStatus;
        this.paymentId= UUID.randomUUID().toString();
    }

    public String getPaymentId() {
        return paymentId;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
}
