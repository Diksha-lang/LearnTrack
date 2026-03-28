package com.airtribe.learntrack.entity;

public class Enrollment {
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    public void display() {
        System.out.println("Student: " + student.getName() + " enrolled in " + course.getName());
    }
}