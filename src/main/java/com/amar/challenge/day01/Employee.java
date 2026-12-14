package com.amar.challenge.day01;

public abstract class Employee {
    private final int id;
    private final String name;
    private final double basicSalary;

    public Employee(int id, String name, double basicSalary) {
        if (id <= 0 || name == null || name.isBlank() || !Double.isFinite(basicSalary) || basicSalary < 0)
            throw new IllegalArgumentException("Invalid employee details");
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public double getBasicSalary() { return basicSalary; }
    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.printf(java.util.Locale.ROOT,
            "ID: %d | Name: %s | Role: %s%nBasic salary: %.2f | Bonus: %.2f | Total: %.2f%n",
            id, name, getClass().getSimpleName(), basicSalary,
            calculateSalary() - basicSalary, calculateSalary());
    }
}
