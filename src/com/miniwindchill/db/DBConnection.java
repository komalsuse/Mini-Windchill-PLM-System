package com.miniwindchill.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/mini_windchill";
    private static final String USER = "root";
    private static final String PASSWORD = "MYSQL@789"; // change this

    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✓ Database connected successfully!");
            } catch (ClassNotFoundException e) {
                System.out.println("✗ MySQL Driver not found: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("✗ Database connection failed: " + e.getMessage());
            }
        }
        return connection;
    }
}