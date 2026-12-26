package com.amar.challenge.day13;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="mapped_employees")
public class Employee {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false,length=100)
    private String name;
    @Column(nullable=false,precision=12,scale=2)
    private BigDecimal salary;
    protected Employee() {}
    public Employee(String name, BigDecimal salary) { this.name=name; this.salary=salary; }
    public Long getId() { return id; }
    @Override public String toString() { return id+" | "+name+" | "+salary; }
}
