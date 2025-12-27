package com.studentmanagement.model;

// Course class demonstrating encapsulation
public class Course {
    private String code;
    private String name;

    public Course(String code, String name) {
        setCode(code);
        setName(name);
    }

    // Encapsulation with getters and setters
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code cannot be empty");
        }
        this.code = code.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        this.name = name.trim();
    }

    @Override
    public String toString() {
        return "Course{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}