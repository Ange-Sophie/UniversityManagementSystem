package com.university.model;

public abstract class Student extends Person {
    private double gpa;

    public Student(int id, String firstName, String lastName, String email, double gpa) {
        super(id, firstName, lastName, email);
        setGpa(gpa);
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0 || gpa > 4) {
            throw new IllegalArgumentException("GPA must be between 0 and 4.");
        }
        this.gpa = gpa;
    }

    public abstract double calculateGPA();

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String toString() {
        return super.toString() + ", GPA: " + gpa;
    }
}
