package com.example.kindergartenmanagementsystem.service;

import com.example.kindergartenmanagementsystem.database.DatabaseConnection;
import com.example.kindergartenmanagementsystem.model.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.time.LocalDate;

public class StudentService {

    // Get all students
    // Get all students
public static ObservableList<Student> getAllStudents() {
    ObservableList<Student> students = FXCollections.observableArrayList();
    String sql = "SELECT * FROM students ORDER BY id ASC";
    
    System.out.println("=== DEBUG: LOADING ALL STUDENTS ===");
    
    try (Connection conn = DatabaseConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        
        int count = 0;
        while (rs.next()) {
            count++;
            Student student = new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getDate("birth_date").toLocalDate(),
                rs.getString("address"),
                rs.getString("allergies")
            );
            System.out.println("DEBUG: Student " + count + " - ID: " + student.getId() + 
                              ", Name: " + student.getName() + 
                              ", Age: " + student.getAge());
            students.add(student);
        }
        System.out.println("DEBUG: Total students loaded: " + count);
        
    } catch (SQLException e) {
        System.err.println("Error getting students: " + e.getMessage());
    }
    return students;
}
    // Add new student
    public static boolean addStudent(Student student) {
        String sql = "INSERT INTO students (name, birth_date, age, address, allergies) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, student.getName());
            pstmt.setDate(2, Date.valueOf(student.getBirthDate()));
            pstmt.setInt(3, student.getAge());
            pstmt.setString(4, student.getAddress());
            pstmt.setString(5, student.getAllergies());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            return false;
        }
    }

    // Update student
public static boolean updateStudent(Student student) {
    String sql = "UPDATE students SET name=?, birth_date=?, age=?, address=?, allergies=? WHERE id=?";
    
    // DEBUG DETAILED
    System.out.println("=== DEBUG UPDATE STUDENT ===");
    System.out.println("DEBUG: Student ID: " + student.getId());
    System.out.println("DEBUG: Student Name: " + student.getName());
    System.out.println("DEBUG: Student Birth Date: " + student.getBirthDate());
    System.out.println("DEBUG: Student Age: " + student.getAge());
    System.out.println("DEBUG: Student Address: " + student.getAddress());
    System.out.println("DEBUG: Student Allergies: " + student.getAllergies());
    
    try (Connection conn = DatabaseConnection.getConnection()) {
        // DEBUG: Check if connection is successful
        if (conn == null) {
            System.out.println("❌ DEBUG: Database connection is NULL!");
            return false;
        }
        System.out.println("✅ DEBUG: Database connection successful");
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setDate(2, Date.valueOf(student.getBirthDate()));
            pstmt.setInt(3, student.getAge());
            pstmt.setString(4, student.getAddress());
            pstmt.setString(5, student.getAllergies());
            pstmt.setInt(6, student.getId());
            
            // DEBUG: Show the actual SQL that will be executed
            System.out.println("DEBUG: SQL to execute: " + pstmt.toString());
            
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("DEBUG: Rows affected in update: " + rowsAffected);
            
            if (rowsAffected > 0) {
                System.out.println("✅ DEBUG: Update SUCCESSFUL");
            } else {
                System.out.println("❌ DEBUG: Update FAILED - No rows affected");
            }
            
            return rowsAffected > 0;
            
        }
    } catch (SQLException e) {
        System.err.println("❌ Error updating student: " + e.getMessage());
        e.printStackTrace();
        return false;
    }
}

    // Delete student
    public static boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }

    // Search students by name
    public static ObservableList<Student> searchStudents(String keyword) {
        ObservableList<Student> students = FXCollections.observableArrayList();
        //String sql = "SELECT * FROM students WHERE name LIKE ? ORDER BY name";
        String sql = "SELECT * FROM students WHERE name LIKE ? ORDER BY id ASC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + keyword + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDate("birth_date").toLocalDate(),
                    rs.getString("address"),
                    rs.getString("allergies")
                );
                students.add(student);
            }
        } catch (SQLException e) {
            System.err.println("Error searching students: " + e.getMessage());
        }
        return students;
    }
}