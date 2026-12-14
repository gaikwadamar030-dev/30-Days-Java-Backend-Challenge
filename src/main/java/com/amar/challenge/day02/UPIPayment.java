package com.amar.challenge.day02;
public class UPIPayment implements Payment {
    @Override public void pay(double amount) {
        System.out.printf(java.util.Locale.ROOT, "UPI payment simulated: INR %.2f%nStatus: SUCCESS%n", amount);
    }
}
