package com.amar.challenge.day14;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="products")
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false,length=100)
    private String name;
    @Column(nullable=false,precision=10,scale=2)
    private BigDecimal price;
    protected Product() {}
    public Product(String name,BigDecimal price) { this.name=name;this.price=price; }
    public Long getId() { return id; }
    public void setPrice(BigDecimal price) { this.price=price; }
    @Override public String toString() { return id+" | "+name+" | "+price; }
}
