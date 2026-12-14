package com.amar.challenge.day05;

import java.util.List;
public class EmployeeAnalysisApp {
    public static void run() {
        System.out.println("========================");
        System.out.println(" EMPLOYEE DATA ANALYSIS ");
        System.out.println("========================");
        List<Employee> employees = List.of(
            new Employee(101, "Amar", "IT", 45000),
            new Employee(102, "Rahul", "HR", 30000),
            new Employee(103, "Priya", "IT", 60000),
            new Employee(104, "Sneha", "Finance", 40000),
            new Employee(105, "Rohit", "IT", 55000),
            new Employee(106, "Pooja", "HR", 35000));
        new EmployeeService().analyze(employees);
    }
    public static void main(String[] args) { run(); }
}
