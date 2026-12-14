package com.amar.challenge.day03;
import java.util.*;
public class StudentService {
    private final Map<Integer, Student> students = new HashMap<>();
    public boolean addStudent(Student student) {
        return students.putIfAbsent(student.getId(), student) == null;
    }
    public Student searchStudent(int id) { return students.get(id); }
    public boolean updateStudent(int id, String name, String branch, double marks) {
        Student student = students.get(id);
        if (student == null) return false;
        student.update(name, branch, marks);
        return true;
    }
    public boolean deleteStudent(int id) { return students.remove(id) != null; }
    public List<Student> listStudents() {
        List<Student> list = new ArrayList<>(students.values());
        list.sort(Comparator.comparingInt(Student::getId));
        return list;
    }
    public List<Student> sortByMarks() {
        List<Student> list = new ArrayList<>(students.values());
        list.sort(Comparator.comparingDouble(Student::getMarks).reversed().thenComparingInt(Student::getId));
        return list;
    }
}
