package com.amar.challenge.day04;
import java.math.BigDecimal;
import java.util.*;
public class BankingApp {
    private static final BankAccount account = new BankAccount();
    public static void run(Scanner sc) {
        while (true) {
            System.out.println("\n===== BANKING APPLICATION (SIMULATION) =====");
            System.out.println("1. Deposit\n2. Withdraw\n3. Balance\n4. History\n0. Back");
            System.out.print("Enter choice: ");
            if (!sc.hasNextLine()) return;
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1", "2" -> {
                    System.out.print("Enter amount: ");
                    if (!sc.hasNextLine()) return;
                    try {
                        BigDecimal amount = new BigDecimal(sc.nextLine().trim());
                        if (choice.equals("1")) { account.deposit(amount); System.out.println("Deposit successful!"); }
                        else { account.withdraw(amount); System.out.println("Withdrawal successful!"); }
                    } catch (InvalidAmountException | InsufficientBalanceException e) {
                        System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
                    } catch (NumberFormatException e) { System.out.println("Enter a valid number!"); }
                    finally { System.out.println("Transaction attempt ended. Balance: INR " + account.getBalance()); }
                }
                case "3" -> System.out.println("Balance: INR " + account.getBalance());
                case "4" -> { if (account.getHistory().isEmpty()) System.out.println("No transactions yet!"); else account.getHistory().forEach(System.out::println); }
                case "0" -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
