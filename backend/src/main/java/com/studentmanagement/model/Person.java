package com.studentmanagement.model;

// Abstract Person class demonstrating abstraction
public abstract class Person {
    private String name;

    public Person(String name) {
        setName(name);
    }

    // Encapsulation with getter and setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    // Abstract method for polymorphism
    public abstract String displayInfo();
}