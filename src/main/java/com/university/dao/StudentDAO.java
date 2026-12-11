package com.university.dao;

import com.university.config.DatabaseConnection;
import com.university.model.Student;
import com.university.model.UndergraduateStudent;
import com.university.model.GraduateStudent;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (first_name, last_name, email, student_type, gpa) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, student.getFirstName());
            statement.setString(2, student.getLastName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student instanceof GraduateStudent ? "GRADUATE" : "UNDERGRADUATE");
            statement.setDouble(5, student.getGpa());
            statement.executeUpdate();
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY student_id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                String type = result.getString("student_type");
                Student student;
                if ("GRADUATE".equalsIgnoreCase(type)) {
                    student = new GraduateStudent(result.getInt("student_id"),
                            result.getString("first_name"), result.getString("last_name"),
                            result.getString("email"), result.getDouble("gpa"));
                } else {
                    student = new UndergraduateStudent(result.getInt("student_id"),
                            result.getString("first_name"), result.getString("last_name"),
                            result.getString("email"), result.getDouble("gpa"));
                }
                students.add(student);
            }
        }
        return students;
    }

    public boolean updateStudent(Student student) throws SQLException {
        String sql = "UPDATE students SET first_name = ?, last_name = ?, email = ?, student_type = ?, gpa = ? WHERE student_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, student.getFirstName());
            statement.setString(2, student.getLastName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student instanceof GraduateStudent ? "GRADUATE" : "UNDERGRADUATE");
            statement.setDouble(5, student.getGpa());
            statement.setInt(6, student.getId());
            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            return statement.executeUpdate() > 0;
        }
    }
}
