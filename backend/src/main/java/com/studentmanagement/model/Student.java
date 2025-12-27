package com.studentmanagement.model;

import java.util.HashMap;
import java.util.Map;

// Student class demonstrating inheritance and polymorphism
public class Student extends Person {
    private String studentId;
    private Map<String, Double> marks; // courseCode -> mark
    private double total;
    private double average;
    private String grade;

    public Student(String studentId, String name) {
        super(name);
        this.studentId = studentId;
        this.marks = new HashMap<>();
        this.total = 0.0;
        this.average = 0.0;
        this.grade = "";
    }

    // Encapsulation with getters
    public String getStudentId() {
        return studentId;
    }

    public Map<String, Double> getMarks() {
        return new HashMap<>(marks); // Return copy for encapsulation
    }

    public double getTotal() {
        return total;
    }

    public double getAverage() {
        return average;
    }

    public String getGrade() {
        return grade;
    }

    // Method to add mark with validation
    public void addMark(String courseCode, double mark) {
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Mark must be between 0 and 100");
        }
        marks.put(courseCode, mark);
        calculateResults();
    }

    // Private method for calculation
    private void calculateResults() {
        if (marks.isEmpty()) {
            total = 0.0;
            average = 0.0;
            grade = "";
            return;
        }
        total = marks.values().stream().mapToDouble(Double::doubleValue).sum();
        average = total / marks.size();
        grade = calculateGrade(average);
    }

    // Private method for grade calculation
    private String calculateGrade(double avg) {
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }

    // Polymorphism: overriding abstract method
    @Override
    public String displayInfo() {
        return String.format("ID: %s, Name: %s, Total: %.0f, Average: %.2f, Grade: %s",
                studentId, getName(), total, average, grade);
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + getName() + '\'' +
                ", total=" + total +
                ", average=" + average +
                ", grade='" + grade + '\'' +
                '}';
    }
}