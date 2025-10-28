/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sims.controller;

/**
 *
 * @author liyuteng
 */

import sims.model.User;
import java.sql.*;

/**
 * User Manager for authentication and user management
 */
public class UserManager {
    
    /**
     * Authenticate user with username and password
     * @param username User's username
     * @param password User's password
     * @return User object if authentication successful, null otherwise
     */
    public User authenticate(String username, String password) {
        String sql = "SELECT * FROM Users WHERE username = ? AND password = ?";
        try (PreparedStatement pstmt = DBHelper.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = new User(
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("role"),
                    rs.getString("fullName")
                );
                System.out.println("✓ User authenticated: " + username);
                return user;
            } else {
                System.out.println("✗ Authentication failed for: " + username);
                return null;
            }
        } catch (SQLException e) {
            System.err.println("✗ Authentication error: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Check if username exists
     * @param username Username to check
     * @return true if exists, false otherwise
     */
    public boolean userExists(String username) {
        String sql = "SELECT COUNT(*) FROM Users WHERE username = ?";
        try (PreparedStatement pstmt = DBHelper.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("✗ Error checking user: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Register a new user
     * @param user User object to register
     * @return true if successful, false otherwise
     */
    public boolean registerUser(User user) {
        if (userExists(user.getUsername())) {
            System.out.println("✗ Username already exists: " + user.getUsername());
            return false;
        }
        
        String sql = "INSERT INTO Users (username, password, role, fullName) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = DBHelper.prepareStatement(sql)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getRole());
            pstmt.setString(4, user.getFullName());
            pstmt.executeUpdate();
            System.out.println("✓ User registered: " + user.getUsername());
            return true;
        } catch (SQLException e) {
            System.err.println("✗ Registration error: " + e.getMessage());
            return false;
        }
    }
}
