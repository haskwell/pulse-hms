package com.pulsehms.repository;

import com.pulsehms.model.User;
import com.pulsehms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthRepository {

    private Connection conn;

    public AuthRepository() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }

    public User findByUsername(String username) {
        String query = "SELECT * FROM USERS WHERE USERNAME = ?";

        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                User user = new User();

                user.setUserID(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));
                user.setCnic(rs.getString("cnic"));
                user.setEmail(rs.getString("email_address"));
                user.setPhoneNumber(rs.getString("phone_number"));
                user.setPassword_hash(rs.getString("password_hash"));
                user.setGender(rs.getString("gender"));
                user.setRole(rs.getString("role"));
                user.setActive(rs.getBoolean("is_active"));

                // Not in DB → default or handle manually
                user.setLoggedIn(false);
                return user;
            }

        } catch (Exception e) {
            System.out.println("DB error: " + e.getMessage());
        }

        return null;
    }

}
