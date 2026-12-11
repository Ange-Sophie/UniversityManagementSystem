package com.university.service;

import com.university.dao.CourseDAO;
import com.university.dao.EnrollmentDAO;
import com.university.dao.StudentDAO;
import com.university.model.Course;
import com.university.model.GraduateStudent;
import com.university.model.Instructor;
import com.university.model.Student;
import com.university.model.UndergraduateStudent;

import java.sql.SQLException;
import java.util.*;

public class UniversityService {
    private final StudentDAO studentDAO = new StudentDAO();
    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    private final List<Student> studentList = new ArrayList<>();
    private final Set<String> courseCodes = new HashSet<>();
    private final Map<String, Instructor> instructorAssignments = new HashMap<>();
    private final Map<Integer, Set<Integer>> courseRosters = new HashMap<>();

    public void addStudent(String firstName, String lastName, String email,
                           String type, double gpa) throws SQLException {
        Student student;
        if (type.equalsIgnoreCase("G")) {
            student = new GraduateStudent(0, firstName, lastName, email, gpa);
        } else {
            student = new UndergraduateStudent(0, firstName, lastName, email, gpa);
        }
        studentDAO.addStudent(student);
        studentList.add(student);
    }

    public List<Student> listStudents() throws SQLException {
        List<Student> students = studentDAO.getAllStudents();
        studentList.clear();
        studentList.addAll(students);
        return students;
    }

    public boolean updateStudent(int id, String firstName, String lastName,
                                 String email, String type, double gpa) throws SQLException {
        Student student = type.equalsIgnoreCase("G")
                ? new GraduateStudent(id, firstName, lastName, email, gpa)
                : new UndergraduateStudent(id, firstName, lastName, email, gpa);
        return studentDAO.updateStudent(student);
    }

    public boolean deleteStudent(int id) throws SQLException {
        return studentDAO.deleteStudent(id);
    }

    public void addCourse(String name, String code, int credits) throws SQLException {
        courseDAO.addCourse(new Course(0, name, code, credits));
        courseCodes.add(code);
    }

    public List<Course> listCourses() throws SQLException {
        List<Course> courses = courseDAO.getAllCourses();
        courseCodes.clear();
        for (Course course : courses) {
            courseCodes.add(course.getCourseCode());
        }
        return courses;
    }

    public boolean updateCourse(int id, String name, String code, int credits) throws SQLException {
        return courseDAO.updateCourse(new Course(id, name, code, credits));
    }

    public boolean deleteCourse(int id) throws SQLException {
        return courseDAO.deleteCourse(id);
    }

    public void enrollStudent(int studentId, int courseId) throws SQLException {
        enrollmentDAO.enrollStudent(studentId, courseId);
        courseRosters.computeIfAbsent(courseId, key -> new HashSet<>()).add(studentId);
    }

    public Map<Integer, Set<Integer>> getCourseRosters() {
        Map<Integer, Set<Integer>> copy = new HashMap<>();
        for (Map.Entry<Integer, Set<Integer>> entry : courseRosters.entrySet()) {
            copy.put(entry.getKey(), new HashSet<>(entry.getValue()));
        }
        return copy;
    }

    public boolean updateGrade(int enrollmentId, String grade) throws SQLException {
        return enrollmentDAO.updateGrade(enrollmentId, grade);
    }

    public List<String> showStudentsAndCourses() throws SQLException {
        return enrollmentDAO.getStudentsWithCourses();
    }

    public void assignInstructor(String courseCode, Instructor instructor) {
        instructorAssignments.put(courseCode, instructor);
    }

    public Map<String, Instructor> getInstructorAssignments() {
        return new HashMap<>(instructorAssignments);
    }
}
