package com.amar.challenge.day03;
public class Student {
    private final int id;
    private String name;
    private String branch;
    private double marks;
    public Student(int id, String name, String branch, double marks) {
        if (id <= 0) throw new IllegalArgumentException("Invalid ID!");
        this.id = id;
        update(name, branch, marks);
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getBranch() { return branch; }
    public double getMarks() { return marks; }
    public void update(String name, String branch, double marks) {
        if (name == null || name.isBlank() || branch == null || branch.isBlank())
            throw new IllegalArgumentException("Name and branch are required!");
        if (!Double.isFinite(marks) || marks < 0 || marks > 100)
            throw new IllegalArgumentException("Marks must be between 0 and 100!");
        this.name = name.trim(); this.branch = branch.trim(); this.marks = marks;
    }
    @Override public String toString() {
        return String.format(java.util.Locale.ROOT, "%d | %s | %s | %.2f", id, name, branch, marks);
    }
}
