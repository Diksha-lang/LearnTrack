package com.airtribe.learntrack.service;

import java.util.ArrayList;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.util.IdGenerator;

public class CourseService {
    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(String name) {
        Course c = new Course(IdGenerator.getCourseId(), name);
        courses.add(c);
        System.out.println("Course added!");
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void viewCourses() {
        for (Course c : courses) {
            c.display();
        }
    }
}