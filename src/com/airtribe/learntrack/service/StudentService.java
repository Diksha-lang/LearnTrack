package com.airtribe.learntrack.service;

import java.util.ArrayList;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.exception.InvalidDataException;

public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name, String email) throws InvalidDataException {
        if (name.isEmpty() || email.isEmpty()) {
            throw new InvalidDataException("Name or Email cannot be empty");
        }

        Student s = new Student(IdGenerator.getStudentId(), name, email);
        students.add(s);
        System.out.println("Student added!");
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void viewStudents() {
        for (Student s : students) {
            s.display();
        }
    }
}