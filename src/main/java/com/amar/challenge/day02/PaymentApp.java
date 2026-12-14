package com.amar.challenge.day02;
import java.util.Scanner;
public class PaymentApp {
    public static void run(Scanner sc) {
        System.out.println("\n===== PAYMENT SYSTEM (SIMULATION) =====");
        System.out.println("1. UPI\n2. Credit Card\n3. Debit Card\n0. Back");
        System.out.print("Enter choice: ");
        if (!sc.hasNextLine()) return;
        String choice = sc.nextLine().trim();
        if (choice.equals("0")) return;
        Payment payment = switch (choice) {
            case "1" -> new UPIPayment();
            case "2" -> new CreditCardPayment();
            case "3" -> new DebitCardPayment();
            default -> null;
        };
        if (payment == null) { System.out.println("Invalid choice!"); return; }
        System.out.print("Enter amount: ");
        if (!sc.hasNextLine()) return;
        try {
            double amount = Double.parseDouble(sc.nextLine().trim());
            new PaymentService().processPayment(payment, amount);
        } catch (NumberFormatException e) { System.out.println("Enter a valid number!"); }
    }
}
