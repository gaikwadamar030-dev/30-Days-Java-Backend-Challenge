package com.amar.challenge.day03;
import java.util.*;
public class StudentApp {
    private static final StudentService service = new StudentService();
    private static String read(Scanner sc, String prompt) {
        System.out.print(prompt); return sc.nextLine().trim();
    }
    private static void display(List<Student> students) {
        if (students.isEmpty()) System.out.println("No students found!");
        else { System.out.println("ID | Name | Branch | Marks"); students.forEach(System.out::println); }
    }
    public static void run(Scanner sc) {
        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add\n2. Display\n3. Search\n4. Update\n5. Delete\n6. Sort by marks\n0. Back");
            try {
                String choice = read(sc, "Enter choice: ");
                switch (choice) {
                    case "1" -> {
                        int id = Integer.parseInt(read(sc, "ID: "));
                        String name = read(sc, "Name: "), branch = read(sc, "Branch: ");
                        double marks = Double.parseDouble(read(sc, "Marks: "));
                        System.out.println(service.addStudent(new Student(id, name, branch, marks)) ? "Student added!" : "Duplicate ID!");
                    }
                    case "2" -> display(service.listStudents());
                    case "3" -> {
                        Student s = service.searchStudent(Integer.parseInt(read(sc, "ID: ")));
                        System.out.println(s == null ? "Student not found!" : s);
                    }
                    case "4" -> {
                        int id = Integer.parseInt(read(sc, "ID: "));
                        if (service.searchStudent(id) == null) { System.out.println("Student not found!"); break; }
                        String name = read(sc, "New name: "), branch = read(sc, "New branch: ");
                        double marks = Double.parseDouble(read(sc, "New marks: "));
                        service.updateStudent(id, name, branch, marks);
                        System.out.println("Student updated!");
                    }
                    case "5" -> System.out.println(service.deleteStudent(Integer.parseInt(read(sc, "ID: "))) ? "Student deleted!" : "Student not found!");
                    case "6" -> display(service.sortByMarks());
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (NumberFormatException e) { System.out.println("Enter a valid number!"); }
              catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
              catch (NoSuchElementException e) { return; }
        }
    }
}
