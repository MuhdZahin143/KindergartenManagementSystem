package com.example.kindergartenmanagementsystem.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/aulad_kindergarten";
    private static final String USERNAME = "root";
    private static final String PASSWORD = ""; // 

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }

    // Test connection
  public static void main(String[] args) {
    System.out.println("Testing database connection...");
    Connection conn = getConnection();
    if (conn != null) {
        System.out.println("Database connected successfully!");
        try { 
            conn.close(); 
            System.out.println("Connection closed.");
        } catch (SQLException e) {}
    } else {
        System.out.println("Database connection failed!");
    }
}
}