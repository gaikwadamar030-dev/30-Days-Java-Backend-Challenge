package com.amar.backend.day21;

import com.amar.backend.day23.ResourceNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public record EmployeePage(List<Employee> employees, int page, int pageSize,
                               long totalElements, int totalPages) {}

    public EmployeePage findAll(String name, int page, int size, String sortBy, String direction) {
        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException("Page must be non-negative and size must be 1 to 100");
        }
        if (!Set.of("id", "name", "salary").contains(sortBy)) {
            throw new IllegalArgumentException("Sort field must be id, name or salary");
        }
        if (!"asc".equalsIgnoreCase(direction) && !"desc".equalsIgnoreCase(direction)) {
            throw new IllegalArgumentException("Direction must be asc or desc");
        }
        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        if (!"id".equals(sortBy)) {
            sort = sort.and(Sort.by("id"));
        }
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Employee> result = repository.findByNameContainingIgnoreCase(name.trim(), pageable);
        return new EmployeePage(result.getContent(), result.getNumber(), result.getSize(),
                result.getTotalElements(), result.getTotalPages());
    }

    public Employee findById(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee with ID " + id + " not found"));
    }
}
