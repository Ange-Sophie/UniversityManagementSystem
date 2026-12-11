package com.university.dao;

import com.university.config.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
    public void enrollStudent(int studentId, int courseId) throws SQLException {
        String sql = "INSERT INTO enrollments (student_id, course_id, enrollment_date) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            statement.setInt(2, courseId);
            statement.setDate(3, Date.valueOf(java.time.LocalDate.now()));
            statement.executeUpdate();
        }
    }

    public boolean updateGrade(int enrollmentId, String grade) throws SQLException {
        String sql = "UPDATE enrollments SET grade = ? WHERE enrollment_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, grade);
            statement.setInt(2, enrollmentId);
            return statement.executeUpdate() > 0;
        }
    }

    public List<String> getStudentsWithCourses() throws SQLException {
        List<String> rows = new ArrayList<>();
        String sql = "SELECT s.student_id, s.first_name, s.last_name, s.email, c.course_name, c.course_code " +
                "FROM students s LEFT JOIN enrollments e ON s.student_id = e.student_id " +
                "LEFT JOIN courses c ON e.course_id = c.course_id ORDER BY s.student_id, c.course_name";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                String courseName = result.getString("course_name");
                if (courseName == null) {
                    courseName = "No course enrolled";
                } else {
                    courseName += " (" + result.getString("course_code") + ")";
                }
                rows.add("Student ID: " + result.getInt("student_id")
                        + " | " + result.getString("first_name") + " "
                        + result.getString("last_name") + " | "
                        + result.getString("email") + " | Course: " + courseName);
            }
        }
        return rows;
    }
}
