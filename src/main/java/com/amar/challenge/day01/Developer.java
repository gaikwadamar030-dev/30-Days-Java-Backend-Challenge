package com.amar.challenge.day01;
public class Developer extends Employee {
    public Developer(int id, String name, double salary) { super(id, name, salary); }
    @Override public double calculateSalary() { return getBasicSalary() + 5000; }
}
