package com.amar.challenge.day06;

public class Product {
    private final int id;
    private final String name, category;
    private final double price;
    public Product(int id, String name, String category, double price) {
        this.id = id; this.name = name; this.category = category; this.price = price;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    @Override public String toString() {
        return String.format("%-5d %-12s %-15s INR %.2f", id, name, category, price);
    }
}
