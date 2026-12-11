# University Management System

A Java console application for the Java BE Phase 1 Capstone. It uses OOP, Java Collections, JDBC, MySQL/MariaDB through XAMPP, and the DAO pattern. It does not use Spring or Spring Boot.

## Requirements

- JDK 27
- IntelliJ IDEA
- Maven
- XAMPP with MySQL/MariaDB

## 1. Create the database

1. Start Apache and MySQL in XAMPP.
2. Open phpMyAdmin at `http://localhost/phpmyadmin`.
3. Open the SQL tab.
4. Copy and run the SQL from the separate file `university_management.sql`.

The SQL file is also included in the `database` folder.

## 2. Configure the database connection

Copy `db.properties.example` and rename the copy to `db.properties`.

Edit the values if your XAMPP MySQL settings are different:

- URL: `jdbc:mysql://localhost:3306/university_management_db`
- Username: usually `root`
- Password: usually blank in a default local XAMPP setup

`db.properties` is ignored by Git, so your local password will not be committed. Do not put real passwords in Java source code or upload your private `db.properties` file.

## 3. Open and run

1. Open the project folder in IntelliJ IDEA.
2. Allow Maven to load the MySQL JDBC dependency.
3. Make sure MySQL is running in XAMPP and the database has been created.
4. Run `src/main/java/com/university/Main.java`.

Or run from the project terminal:

```bash
mvn clean compile
mvn exec:java
```

## Features

- Add, list, update, and delete students
- Add, list, update, and delete courses
- Enroll a student in a course
- View students and their courses using an SQL JOIN
- Use `PreparedStatement` for database input
- Handle invalid menu input and database errors
- Demonstrate inheritance, encapsulation, polymorphism, List, Set, and Map. The service keeps a student list, course-code set, course rosters, and instructor assignments.

## Project structure

```text
UniversityManagementSystem/
├── database/
│   └── university_management.sql
├── src/main/java/com/university/
│   ├── Main.java
│   ├── config/
│   │   └── DatabaseConnection.java
│   ├── dao/
│   │   ├── StudentDAO.java
│   │   ├── CourseDAO.java
│   │   └── EnrollmentDAO.java
│   ├── model/
│   │   ├── Person.java
│   │   ├── Student.java
│   │   ├── UndergraduateStudent.java
│   │   ├── GraduateStudent.java
│   │   ├── Instructor.java
│   │   └── Course.java
│   └── service/
│       └── UniversityService.java
├── db.properties.example
├── .gitignore
└── pom.xml
```

## GitHub workflow

Use a separate branch for each feature. Example:

```bash
git init
git add .
git commit -m "Create project structure and OOP models"
git branch -M main
git remote add origin YOUR_GITHUB_REPOSITORY_URL
git push -u origin main

git checkout -b feature/jdbc-database
git add .
git commit -m "Add JDBC connection and DAO classes"
git push -u origin feature/jdbc-database
```

Create a Pull Request on GitHub from `feature/jdbc-database` into `main`, review it, and merge it. Repeat with branches such as `feature/console-menu` and `feature/exception-handling`.

Never commit `db.properties`, passwords, or private connection details.
