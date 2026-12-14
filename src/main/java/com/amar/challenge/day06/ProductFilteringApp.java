package com.amar.challenge.day06;

import java.util.List;
public class ProductFilteringApp {
    public static void run() {
        System.out.println("=== PRODUCT FILTERING SYSTEM (Lambda Expressions) ===");
        List<Product> products = List.of(
            new Product(101, "Laptop", "Electronics", 55000),
            new Product(102, "Mouse", "Electronics", 800),
            new Product(103, "Keyboard", "Electronics", 1500),
            new Product(104, "Mobile", "Electronics", 28000),
            new Product(105, "Shoes", "Fashion", 2500),
            new Product(106, "T-Shirt", "Fashion", 900));
        ProductService service = new ProductService();
        System.out.println("\n--- All Products ---");
        service.displayAll(products);
        System.out.println("\n--- Products with Price > 2000 ---");
        service.displayAll(service.filter(products, p -> p.getPrice() > 2000));
        System.out.println("\n--- Products in Category: Electronics ---");
        service.displayAll(service.filter(products, p -> p.getCategory().equalsIgnoreCase("Electronics")));
        System.out.println("\n--- Products Sorted by Price (Low to High) ---");
        service.displayAll(service.sortByPrice(products));
    }
    public static void main(String[] args) { run(); }
}
