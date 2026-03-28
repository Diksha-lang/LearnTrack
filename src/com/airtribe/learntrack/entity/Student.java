package com.airtribe.learntrack.entity;

public class Student extends Person {
    private String email;
    private boolean active;

    public Student(int id, String name, String email) {
        super(id, name);
        this.email = email;
        this.active = true;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    public void deactivate() {
        this.active = false;
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email + ", Active: " + active);
    }
}