package com.amar.challenge.day05;

import java.util.List;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class EmployeeService {
    public void analyze(List<Employee> employees) {
        System.out.println("\n--- All Employees ---");
        employees.forEach(System.out::println);
        System.out.println("\n--- Salary Above 40000 ---");
        employees.stream().filter(e -> e.getSalary() > 40000).forEach(System.out::println);
        System.out.println("\n--- Salary High to Low ---");
        employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).forEach(System.out::println);
        System.out.println("\n--- Highest Salary ---");
        employees.stream().max(Comparator.comparingDouble(Employee::getSalary)).ifPresent(System.out::println);
        double total = employees.stream().map(Employee::getSalary).reduce(0.0, Double::sum);
        System.out.println("\nTotal Salary: " + total);
        double average = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0.0);
        System.out.printf("Average Salary: %.2f%n", average);
        long count = employees.stream().filter(e -> e.getSalary() > 40000).count();
        System.out.println("Employees Above 40000: " + count);
        System.out.println("\n--- Department Wise Employees ---");
        employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, TreeMap::new,
            Collectors.mapping(Employee::getName, Collectors.toList())))
            .forEach((dept, names) -> System.out.println(dept + " : " + names));
    }
}
