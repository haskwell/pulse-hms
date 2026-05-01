package com.pulsehms.auth.repository;

import com.pulsehms.model.User;
import com.pulsehms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthRepository {

    private final Connection conn;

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

                user.setUserID(rs.getInt("USER_ID"));
                user.setUsername(rs.getString("USERNAME"));
                user.setFirstName(rs.getString("FIRST_NAME"));
                user.setLastName(rs.getString("LAST_NAME"));
                user.setCnic(rs.getString("CNIC"));
                user.setEmail(rs.getString("EMAIL_ADDRESS"));
                user.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                user.setPasswordHash(rs.getString("PASSWORD_HASH"));
                user.setGender(rs.getString("GENDER"));
                user.setRole(rs.getString("ROLE"));
                user.setActive(rs.getBoolean("IS_ACTIVE"));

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
