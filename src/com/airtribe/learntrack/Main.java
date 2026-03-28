package com.airtribe.learntrack;

import java.util.Scanner;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.exception.InvalidDataException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Course");
            System.out.println("4. View Courses");
            System.out.println("5. Enroll Student");
            System.out.println("6. View Enrollments");
            System.out.println("7. Exit");

            try {
                System.out.print("Enter choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter email: ");
                        String email = sc.nextLine();

                        studentService.addStudent(name, email);
                        break;

                    case 2:
                        studentService.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter course name: ");
                        String cname = sc.nextLine();

                        courseService.addCourse(cname);
                        break;

                    case 4:
                        courseService.viewCourses();
                        break;

                    case 5:
                        System.out.println("Select student index:");
                        studentService.viewStudents();
                        int sIndex = Integer.parseInt(sc.nextLine());

                        System.out.println("Select course index:");
                        courseService.viewCourses();
                        int cIndex = Integer.parseInt(sc.nextLine());

                        Student s = studentService.getStudents().get(sIndex - 1);
                        Course c = courseService.getCourses().get(cIndex - 1);

                        enrollmentService.enroll(s, c);
                        break;

                    case 6:
                        enrollmentService.viewEnrollments();
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid option!");
                }

            } catch (InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Invalid input! Try again.");
            }
        }
    }
}