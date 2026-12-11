package com.university.model;

public class GraduateStudent extends Student {
    public GraduateStudent(int id, String firstName, String lastName,
                           String email, double gpa) {
        super(id, firstName, lastName, email, gpa);
    }

    @Override
    public double calculateGPA() {
        return Math.min(4.0, getGpa() * 1.05);
    }

    @Override
    public String getRole() {
        return "Graduate Student";
    }
}
