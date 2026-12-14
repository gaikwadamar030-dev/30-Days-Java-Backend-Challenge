package com.amar.challenge.day01;
public class Manager extends Employee {
    public Manager(int id, String name, double salary) { super(id, name, salary); }
    @Override public double calculateSalary() { return getBasicSalary() + 10000; }
}
