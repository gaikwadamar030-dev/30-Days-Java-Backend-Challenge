package com.amar.challenge.day02;
public class DebitCardPayment implements Payment {
    @Override public void pay(double amount) {
        System.out.printf(java.util.Locale.ROOT, "Debit Card payment simulated: INR %.2f%nStatus: SUCCESS%n", amount);
    }
}
