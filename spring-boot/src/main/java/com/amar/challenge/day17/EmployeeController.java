package com.amar.challenge.day17;

import com.amar.challenge.day18.ResourceNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Set;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeRepository repository;
    public EmployeeController(EmployeeRepository repository) { this.repository = repository; }

    @GetMapping
    public Page<Employee> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,
            @RequestParam(required = false) String department) {
        if (page < 0 || size < 1 || size > 100)
            throw new IllegalArgumentException("page must be >= 0 and size must be 1-100");
        if (!Set.of("id", "name", "department", "salary").contains(sortBy))
            throw new IllegalArgumentException("Invalid sortBy field");
        Sort.Direction order = Sort.Direction.fromString(direction);
        Pageable pageable = PageRequest.of(page, size, Sort.by(order, sortBy));
        return department == null || department.isBlank()
            ? repository.findAll(pageable)
            : repository.findByDepartmentIgnoreCase(department, pageable);
    }

    @GetMapping("/{id}")
    public Employee findById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Employee not found: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@RequestBody Employee input) {
        return repository.save(new Employee(input.getName(), input.getDepartment(), input.getSalary()));
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee input) {
        Employee employee = findById(id);
        employee.setName(input.getName());
        employee.setDepartment(input.getDepartment());
        employee.setSalary(input.getSalary());
        return repository.save(employee);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { repository.delete(findById(id)); }
}
