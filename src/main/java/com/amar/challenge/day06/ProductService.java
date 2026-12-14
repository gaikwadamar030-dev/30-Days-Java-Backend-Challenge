package com.amar.challenge.day06;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ProductService {
    public List<Product> filter(List<Product> products, Predicate<Product> condition) {
        List<Product> result = new ArrayList<>();
        products.forEach(p -> { if (condition.test(p)) result.add(p); });
        return result;
    }
    public List<Product> sortByPrice(List<Product> products) {
        List<Product> sorted = new ArrayList<>(products);
        sorted.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
        return sorted;
    }
    public void displayAll(List<Product> products) {
        System.out.printf("%-5s %-12s %-15s %s%n", "ID", "Name", "Category", "Price");
        products.forEach(p -> System.out.println(p));
    }
}
