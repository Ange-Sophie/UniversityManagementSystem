package com.university.model;

public class UndergraduateStudent extends Student {
    public UndergraduateStudent(int id, String firstName, String lastName,
                                String email, double gpa) {
        super(id, firstName, lastName, email, gpa);
    }

    @Override
    public double calculateGPA() {
        return getGpa();
    }

    @Override
    public String getRole() {
        return "Undergraduate Student";
    }
}
