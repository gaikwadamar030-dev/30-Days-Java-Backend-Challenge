package com.amar.challenge.day16;

import java.util.List;
import com.amar.challenge.day15.Student;
import com.amar.challenge.day15.StudentRepository;
import com.amar.challenge.day18.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository repository;

    // Day 16: constructor dependency injection
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> findAll() { return repository.findAll(); }
    public Student findById(Long id) {
        return repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Student not found: " + id));
    }
    public Student create(Student input) {
        return repository.save(new Student(input.getName(), input.getEmail(), input.getCourse()));
    }
    public Student update(Long id, Student input) {
        Student student = findById(id);
        student.setName(input.getName());
        student.setEmail(input.getEmail());
        student.setCourse(input.getCourse());
        return repository.save(student);
    }
    public void delete(Long id) { repository.delete(findById(id)); }
}
