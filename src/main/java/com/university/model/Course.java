package com.university.model;

public class Course {
    private int id;
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, String courseName, String courseCode, int credits) {
        this.id = id;
        this.courseName = courseName;
        this.courseCode = courseCode;
        setCredits(credits);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException("Credits must be greater than zero.");
        }
        this.credits = credits;
    }

    @Override
    public String toString() {
        return "Course ID: " + id + ", Name: " + courseName
                + ", Code: " + courseCode + ", Credits: " + credits;
    }
}
