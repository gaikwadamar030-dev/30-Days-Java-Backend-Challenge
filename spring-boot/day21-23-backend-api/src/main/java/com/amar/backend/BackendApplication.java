package com.amar.backend;

import com.amar.backend.day21.Employee;
import com.amar.backend.day21.EmployeeRepository;
import com.amar.backend.day22.Account;
import com.amar.backend.day22.AccountRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class BackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }

    @Bean
    ApplicationRunner seedData(EmployeeRepository employees, AccountRepository accounts) {
        return args -> {
            if (employees.count() == 0) {
                employees.saveAll(List.of(
                    new Employee(101L, "Amar", 45000),
                    new Employee(102L, "Sneha", 40000),
                    new Employee(103L, "Rahul", 55000),
                    new Employee(104L, "Priya", 35000),
                    new Employee(106L, "Neha", 30000),
                    new Employee(107L, "Rohan", 32000),
                    new Employee(108L, "Amit", 28000),
                    new Employee(109L, "Pooja", 27000),
                    new Employee(110L, "Kiran", 25000),
                    new Employee(111L, "Sagar", 20000)
                ));
            }
            if (accounts.count() == 0) {
                accounts.saveAll(List.of(
                    new Account(1L, new BigDecimal("10000.00")),
                    new Account(2L, new BigDecimal("5000.00"))
                ));
            }
        };
    }
}
