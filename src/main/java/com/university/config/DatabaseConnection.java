package com.university.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/university_management_db";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();

        try (FileInputStream input = new FileInputStream("db.properties")) {
            properties.load(input);
        } catch (IOException ignored) {
        }

        String url = System.getenv().getOrDefault("DB_URL",
                properties.getProperty("db.url", DEFAULT_URL));
        String user = System.getenv().getOrDefault("DB_USER",
                properties.getProperty("db.username", DEFAULT_USER));
        String password = System.getenv().getOrDefault("DB_PASSWORD",
                properties.getProperty("db.password", DEFAULT_PASSWORD));

        return DriverManager.getConnection(url, user, password);
    }
}
