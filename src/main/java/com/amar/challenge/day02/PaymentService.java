package com.amar.challenge.day02;
public class PaymentService {
    public void processPayment(Payment payment, double amount) {
        if (payment == null || !Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid payment or amount!");
            return;
        }
        payment.pay(amount);
    }
}
