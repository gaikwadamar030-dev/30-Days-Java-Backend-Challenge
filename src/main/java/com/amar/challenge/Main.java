package com.amar.challenge;

import java.util.Scanner;
import com.amar.challenge.day01.EmployeeApp;
import com.amar.challenge.day02.PaymentApp;
import com.amar.challenge.day03.StudentApp;
import com.amar.challenge.day04.BankingApp;
import com.amar.challenge.day05.EmployeeAnalysisApp;
import com.amar.challenge.day06.ProductFilteringApp;
import com.amar.challenge.day07.TicketBookingApp;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n===== 30 DAYS JAVA BACKEND CHALLENGE =====");
                System.out.println("1. Employee Management (OOP)");
                System.out.println("2. Payment System (Interfaces)");
                System.out.println("3. Student Management (Collections)");
                System.out.println("4. Banking Application (Exceptions)");
                System.out.println("5. Employee Data Analysis (Streams)");
                System.out.println("6. Product Filtering (Lambdas)");
                System.out.println("7. Ticket Booking (Multithreading)");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                if (!sc.hasNextLine()) return;
                switch (sc.nextLine().trim()) {
                    case "1" -> EmployeeApp.run();
                    case "2" -> PaymentApp.run(sc);
                    case "3" -> StudentApp.run(sc);
                    case "4" -> BankingApp.run(sc);
                    case "5" -> EmployeeAnalysisApp.run();
                    case "6" -> ProductFilteringApp.run();
                    case "7" -> TicketBookingApp.run();
                    case "0" -> { System.out.println("Goodbye!"); return; }
                    default -> System.out.println("Invalid choice!");
                }
            }
        }
    }
}
