package com.amar.employeeapi.repository;

import com.amar.employeeapi.model.Employee;
import org.springframework.stereotype.Repository;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class EmployeeRepository {
    private final ConcurrentHashMap<Integer, Employee> employees = new ConcurrentHashMap<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    public Employee create(Employee input) {
        int id = nextId.getAndIncrement();
        Employee employee = new Employee(id, input.name(), input.department(), input.salary());
        employees.put(id, employee);
        return employee;
    }

    public List<Employee> findAll() {
        return employees.values().stream()
                .sorted(Comparator.comparing(Employee::id))
                .toList();
    }

    public Optional<Employee> findById(int id) {
        return Optional.ofNullable(employees.get(id));
    }

    public Optional<Employee> update(int id, Employee input) {
        Employee employee = new Employee(id, input.name(), input.department(), input.salary());
        return Optional.ofNullable(employees.computeIfPresent(id, (key, old) -> employee));
    }

    public boolean deleteById(int id) {
        return employees.remove(id) != null;
    }

    public List<Employee> findByDepartment(String department) {
        return findAll().stream()
                .filter(employee -> employee.department().equalsIgnoreCase(department))
                .toList();
    }
}
