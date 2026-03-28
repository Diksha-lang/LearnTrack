package com.airtribe.learntrack.service;

import java.util.ArrayList;
import com.airtribe.learntrack.entity.*;

public class EnrollmentService {
    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void enroll(Student s, Course c) {
        Enrollment e = new Enrollment(s, c);
        enrollments.add(e);
        System.out.println("Enrollment successful!");
    }

    public void viewEnrollments() {
        for (Enrollment e : enrollments) {
            e.display();
        }
    }
}