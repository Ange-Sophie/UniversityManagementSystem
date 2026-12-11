CREATE DATABASE IF NOT EXISTS university_management_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE university_management_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(60) NOT NULL,
    last_name VARCHAR(60) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    student_type VARCHAR(20) NOT NULL,
    gpa DECIMAL(3,2) NOT NULL DEFAULT 0.00
);

CREATE TABLE IF NOT EXISTS courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    course_code VARCHAR(20) NOT NULL UNIQUE,
    credits INT NOT NULL
);

CREATE TABLE IF NOT EXISTS enrollments (
    enrollment_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    grade VARCHAR(5),
    CONSTRAINT fk_enrollment_student FOREIGN KEY (student_id)
        REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_enrollment_course FOREIGN KEY (course_id)
        REFERENCES courses(course_id) ON DELETE CASCADE,
    CONSTRAINT uq_student_course UNIQUE (student_id, course_id)
);

INSERT INTO courses (course_name, course_code, credits)
VALUES
('Java Programming', 'JAVA101', 4),
('Database Systems', 'DB102', 3),
('Web Development', 'WEB103', 3)
ON DUPLICATE KEY UPDATE course_name = VALUES(course_name);
