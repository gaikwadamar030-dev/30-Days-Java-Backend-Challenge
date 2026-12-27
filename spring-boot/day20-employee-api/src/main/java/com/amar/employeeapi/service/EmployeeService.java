package com.amar.employeeapi.service;

import com.amar.employeeapi.exception.EmployeeNotFoundException;
import com.amar.employeeapi.model.Employee;
import com.amar.employeeapi.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee create(Employee input) {
        return repository.create(validate(input));
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Employee findById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    public Employee update(int id, Employee input) {
        return repository.update(id, validate(input))
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    public void delete(int id) {
        if (!repository.deleteById(id)) {
            throw new EmployeeNotFoundException(id);
        }
    }

    public List<Employee> searchByDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department is required");
        }
        return repository.findByDepartment(department.trim());
    }

    private Employee validate(Employee input) {
        if (input == null || input.name() == null || input.name().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (input.department() == null || input.department().isBlank()) {
            throw new IllegalArgumentException("Department is required");
        }
        if (!Double.isFinite(input.salary()) || input.salary() <= 0) {
            throw new IllegalArgumentException("Salary must be positive");
        }
        return new Employee(null, input.name().trim(), input.department().trim(), input.salary());
    }
}
