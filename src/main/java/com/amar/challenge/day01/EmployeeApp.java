package com.amar.challenge.day01;
public class EmployeeApp {
    public static void run() {
        System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
        Employee[] employees = {new Developer(101, "Amar", 30000), new Manager(102, "Rahul", 50000)};
        for (Employee employee : employees) employee.displayDetails();
    }
}
