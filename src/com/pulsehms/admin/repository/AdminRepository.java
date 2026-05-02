package com.pulsehms.admin.repository;

import com.pulsehms.shared.model.User;
import com.pulsehms.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    private final Connection conn;

    public AdminRepository() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }

    // ---------------------------------------------------------------
    // findAll  –  returns every user (optionally filtered by role)
    // ---------------------------------------------------------------
    public List<User> findAll(String roleFilter) {
        List<User> users = new ArrayList<>();

        String query = (roleFilter == null || roleFilter.equalsIgnoreCase("All Roles"))
                ? "SELECT * FROM USERS ORDER BY USER_ID"
                : "SELECT * FROM USERS WHERE ROLE = ? ORDER BY USER_ID";

        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            if (roleFilter != null && !roleFilter.equalsIgnoreCase("All Roles")) {
                stmt.setString(1, roleFilter);
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                users.add(mapRow(rs));
            }

        } catch (Exception e) {
            System.out.println("AdminRepository.findAll error: " + e.getMessage());
        }

        return users;
    }

    // ---------------------------------------------------------------
    // search  –  search by name fragment, CNIC, or user-id string
    // ---------------------------------------------------------------
    public List<User> search(String keyword, String roleFilter) {
        List<User> users = new ArrayList<>();

        boolean hasRole = roleFilter != null && !roleFilter.equalsIgnoreCase("All Roles");

        String base = "SELECT * FROM USERS WHERE "
                + "(CONCAT(FIRST_NAME,' ',LAST_NAME) LIKE ? OR CNIC LIKE ? OR CAST(USER_ID AS CHAR) LIKE ?)";

        if (hasRole) {
            base += " AND ROLE = ?";
        }
        base += " ORDER BY USER_ID";

        try {
            PreparedStatement stmt = conn.prepareStatement(base);
            String like = "%" + keyword + "%";
            stmt.setString(1, like);
            stmt.setString(2, like);
            stmt.setString(3, like);
            if (hasRole) {
                stmt.setString(4, roleFilter);
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                users.add(mapRow(rs));
            }

        } catch (Exception e) {
            System.out.println("AdminRepository.search error: " + e.getMessage());
        }

        return users;
    }

    // ---------------------------------------------------------------
    // findById
    // ---------------------------------------------------------------
    public User findById(int userId) {
        String query = "SELECT * FROM USERS WHERE USER_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (Exception e) {
            System.out.println("AdminRepository.findById error: " + e.getMessage());
        }
        return null;
    }

    // ---------------------------------------------------------------
    // save  –  INSERT a brand-new user; returns the generated USER_ID
    //          or -1 on failure.
    // ---------------------------------------------------------------
    public int save(User user) {
        String query = "INSERT INTO USERS "
                + "(USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, PHONE_NUMBER, "
                + " PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 1)";

        try {
            PreparedStatement stmt = conn.prepareStatement(query,
                    PreparedStatement.RETURN_GENERATED_KEYS);

            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getFirstName());
            stmt.setString(3, user.getLastName());
            stmt.setString(4, user.getCnic());
            stmt.setString(5, user.getEmail());
            stmt.setString(6, user.getPhoneNumber());
            stmt.setString(7, user.getPasswordHash());
            stmt.setString(8, user.getGender());
            stmt.setString(9, user.getRole());

            int affected = stmt.executeUpdate();
            if (affected > 0) {
                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }

        } catch (Exception e) {
            System.out.println("AdminRepository.save error: " + e.getMessage());
        }

        return -1;
    }

    // ---------------------------------------------------------------
    // insertRoleRow  –  after saving to USERS, insert role-specific row
    //   Doctor  → minimal row (department_id=1, specialization, qualification, fee)
    //   Nurse   → NURSE table
    //   Staff   → STAFF table
    //   Patient → PATIENT table (minimal mandatory fields)
    // ---------------------------------------------------------------
    public boolean insertRoleRow(int userId, String role) {
        try {
            switch (role) {
                case "Doctor": {
                    String q = "INSERT INTO DOCTOR "
                            + "(USER_ID, DEPARTMENT_ID, SPECIALIZATION, QUALIFICATION, CONSULTATION_FEE) "
                            + "VALUES (?, 1, 'General', 'MBBS', 0.00)";
                    PreparedStatement stmt = conn.prepareStatement(q);
                    stmt.setInt(1, userId);
                    stmt.executeUpdate();
                    break;
                }
                case "Nurse": {
                    String q = "INSERT INTO NURSE (USER_ID, DEPARTMENT_ID, SHIFT) VALUES (?, 1, 'Morning')";
                    PreparedStatement stmt = conn.prepareStatement(q);
                    stmt.setInt(1, userId);
                    stmt.executeUpdate();
                    break;
                }
                case "Staff": {
                    String q = "INSERT INTO STAFF (USER_ID, DEPARTMENT_ID, SHIFT) VALUES (?, 1, 'Morning')";
                    PreparedStatement stmt = conn.prepareStatement(q);
                    stmt.setInt(1, userId);
                    stmt.executeUpdate();
                    break;
                }
                case "Patient": {
                    String q = "INSERT INTO PATIENT "
                            + "(USER_ID, DOB, EMERGENCY_NAME, EMERGENCY_PHONE) "
                            + "VALUES (?, '2000-01-01', 'Emergency Contact', '0300-0000000')";
                    PreparedStatement stmt = conn.prepareStatement(q);
                    stmt.setInt(1, userId);
                    stmt.executeUpdate();
                    break;
                }
                default:
                    // Admin has no separate role table
                    break;
            }
            return true;

        } catch (Exception e) {
            System.out.println("AdminRepository.insertRoleRow error: " + e.getMessage());
            return false;
        }
    }

    // ---------------------------------------------------------------
    // updateStatus  –  deactivate (IS_ACTIVE = 0) a user
    // ---------------------------------------------------------------
    public boolean updateStatus(int userId, boolean active) {
        String query = "UPDATE USERS SET IS_ACTIVE = ? WHERE USER_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, active ? 1 : 0);
            stmt.setInt(2, userId);
            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("AdminRepository.updateStatus error: " + e.getMessage());
            return false;
        }
    }

    // ---------------------------------------------------------------
    // existsByCnic / existsByUsername  –  duplicate checks
    // ---------------------------------------------------------------
    public boolean existsByCnic(String cnic) {
        return existsByField("CNIC", cnic);
    }

    public boolean existsByUsername(String username) {
        return existsByField("USERNAME", username);
    }

    private boolean existsByField(String column, String value) {
        String query = "SELECT 1 FROM USERS WHERE " + column + " = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, value);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("AdminRepository.existsByField error: " + e.getMessage());
            return false;
        }
    }

    // ---------------------------------------------------------------
    // helper: map a ResultSet row → User
    // ---------------------------------------------------------------
    private User mapRow(ResultSet rs) throws Exception {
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
        return user;
    }
}