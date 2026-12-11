package com.university;

import com.university.model.Course;
import com.university.model.Student;
import com.university.service.UniversityService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final UniversityService service = new UniversityService();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> listStudents();
                    case 3 -> updateStudent();
                    case 4 -> deleteStudent();
                    case 5 -> addCourse();
                    case 6 -> listCourses();
                    case 7 -> updateCourse();
                    case 8 -> deleteCourse();
                    case 9 -> enrollStudent();
                    case 10 -> viewStudentCourses();
                    case 11 -> updateEnrollmentGrade();
                    case 0 -> running = false;
                    default -> System.out.println("Please choose a valid menu option.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Input error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }

        System.out.println("Thank you for using the University Management System.");
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n===== UNIVERSITY MANAGEMENT SYSTEM =====");
        System.out.println("1. Add student");
        System.out.println("2. List students");
        System.out.println("3. Update student");
        System.out.println("4. Delete student");
        System.out.println("5. Add course");
        System.out.println("6. List courses");
        System.out.println("7. Update course");
        System.out.println("8. Delete course");
        System.out.println("9. Enroll student in a course");
        System.out.println("10. View students with their courses");
        System.out.println("11. Update enrollment grade");
        System.out.println("0. Exit");
    }

    private static void addStudent() throws SQLException {
        System.out.println("\nAdd Student");
        String firstName = readText("First name: ");
        String lastName = readText("Last name: ");
        String email = readText("Email: ");
        String type = readStudentType();
        double gpa = readDouble("GPA (0-4): ");
        service.addStudent(firstName, lastName, email, type, gpa);
        System.out.println("Student added successfully.");
    }

    private static void listStudents() throws SQLException {
        List<Student> students = service.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
            System.out.println("Calculated GPA: " + student.calculateGPA());
        }
    }

    private static void updateStudent() throws SQLException {
        int id = readInt("Student ID to update: ");
        String firstName = readText("New first name: ");
        String lastName = readText("New last name: ");
        String email = readText("New email: ");
        String type = readStudentType();
        double gpa = readDouble("New GPA (0-4): ");
        boolean updated = service.updateStudent(id, firstName, lastName, email, type, gpa);
        System.out.println(updated ? "Student updated." : "Student ID not found.");
    }

    private static void deleteStudent() throws SQLException {
        int id = readInt("Student ID to delete: ");
        boolean deleted = service.deleteStudent(id);
        System.out.println(deleted ? "Student deleted." : "Student ID not found.");
    }

    private static void addCourse() throws SQLException {
        String name = readText("Course name: ");
        String code = readText("Course code: ").toUpperCase();
        int credits = readInt("Credits: ");
        service.addCourse(name, code, credits);
        System.out.println("Course added successfully.");
    }

    private static void listCourses() throws SQLException {
        List<Course> courses = service.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    private static void updateCourse() throws SQLException {
        int id = readInt("Course ID to update: ");
        String name = readText("New course name: ");
        String code = readText("New course code: ").toUpperCase();
        int credits = readInt("New credits: ");
        boolean updated = service.updateCourse(id, name, code, credits);
        System.out.println(updated ? "Course updated." : "Course ID not found.");
    }

    private static void deleteCourse() throws SQLException {
        int id = readInt("Course ID to delete: ");
        boolean deleted = service.deleteCourse(id);
        System.out.println(deleted ? "Course deleted." : "Course ID not found.");
    }

    private static void enrollStudent() throws SQLException {
        int studentId = readInt("Student ID: ");
        int courseId = readInt("Course ID: ");
        service.enrollStudent(studentId, courseId);
        System.out.println("Student enrolled successfully.");
    }

    private static void viewStudentCourses() throws SQLException {
        List<String> rows = service.showStudentsAndCourses();
        if (rows.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (String row : rows) {
            System.out.println(row);
        }
    }

    private static void updateEnrollmentGrade() throws SQLException {
        int enrollmentId = readInt("Enrollment ID: ");
        String grade = readText("Grade: ").toUpperCase();
        boolean updated = service.updateGrade(enrollmentId, grade);
        System.out.println(updated ? "Grade updated." : "Enrollment ID not found.");
    }

    private static String readStudentType() {
        while (true) {
            String type = readText("Student type (U = Undergraduate, G = Graduate): ");
            if (type.equalsIgnoreCase("U") || type.equalsIgnoreCase("G")) {
                return type;
            }
            System.out.println("Enter U or G.");
        }
    }

    private static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}
