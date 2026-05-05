package com.pulsehms.shared.repository;

import com.pulsehms.shared.model.Nurse;
import com.pulsehms.shared.repository.mappers.NurseMapper;
import com.pulsehms.shared.util.Response;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class NurseRepository extends BaseRepository{

    public NurseRepository(){
        super();
    }

    public Response<List<Nurse>> getAllNurses() {
        String query = "SELECT u.*, n.* FROM USERS u JOIN NURSE n ON u.USER_ID = n.USER_ID";
        List<Nurse> nurses = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Nurse nurse = NurseMapper.map(rs);
                nurses.add(nurse);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Nurses fetched", nurses);
    }
    public Response<List<Nurse>> searchNurses(String query) {
        String sql = "SELECT u.*, n.* FROM USERS u JOIN NURSE n ON u.USER_ID = n.USER_ID " +
                "WHERE u.USERNAME LIKE ? OR u.FIRST_NAME LIKE ? OR u.LAST_NAME LIKE ? OR " +
                "u.CNIC LIKE ? OR u.EMAIL_ADDRESS LIKE ? OR u.PHONE_NUMBER LIKE ? OR " +
                "n.SHIFT LIKE ?";
        List<Nurse> nurses = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            String searchPattern = "%" + query + "%";
            for (int i = 1; i <= 7; i++) {
                stmt.setString(i, searchPattern);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Nurse nurse = NurseMapper.map(rs);
                nurses.add(nurse);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Nurses searched", nurses);
    }
    public Response<Nurse> addNurse(Nurse nurse) {
        String userSql = "INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, " +
                "PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE, CREATED_DATE) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        String nurseSql = "INSERT INTO NURSE (USER_ID, DEPARTMENT_ID, SHIFT) VALUES (?, ?, ?)";

        try {
            conn.setAutoCommit(false);

            PreparedStatement userStmt = conn.prepareStatement(userSql, PreparedStatement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, nurse.getUsername());
            userStmt.setString(2, nurse.getFirstName());
            userStmt.setString(3, nurse.getLastName());
            userStmt.setString(4, nurse.getCnic());
            userStmt.setString(5, nurse.getEmail());
            userStmt.setString(6, nurse.getPhoneNumber());
            userStmt.setString(7, nurse.getPasswordHash());
            userStmt.setString(8, nurse.getGender());
            userStmt.setString(9, nurse.getRole());
            userStmt.setBoolean(10, nurse.isActive());

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert user record", null);
            }

            ResultSet generatedKeys = userStmt.getGeneratedKeys();
            if (!generatedKeys.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated user ID", null);
            }
            int userId = generatedKeys.getInt(1);

            PreparedStatement nurseStmt = conn.prepareStatement(nurseSql);
            nurseStmt.setInt(1, userId);
            nurseStmt.setInt(2, nurse.getDepartmentID());
            nurseStmt.setString(3, nurse.getShift());

            int nurseRowsAffected = nurseStmt.executeUpdate();
            if (nurseRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert nurse record", null);
            }

            ResultSet generatedKeysNurse = nurseStmt.getGeneratedKeys();
            if (!generatedKeysNurse.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated nurse ID", null);
            }
            int nurseId = generatedKeysNurse.getInt(1);
            nurse.setNurseID(nurseId);
            nurse.setUserID(userId);
            conn.commit();

            return new Response<>(true, "Nurse added successfully", nurse);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error adding nurse: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public Response<Nurse> updateNurse(Nurse nurse) {
        String userSql = "UPDATE USERS SET USERNAME = ?, FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                "PHONE_NUMBER = ?, PASSWORD_HASH = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String nurseSql = "UPDATE NURSE SET DEPARTMENT_ID = ?, SHIFT = ? WHERE USER_ID IN " +
                "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, nurse.getUsername());
            userStmt.setString(2, nurse.getFirstName());
            userStmt.setString(3, nurse.getLastName());
            userStmt.setString(4, nurse.getCnic());
            userStmt.setString(5, nurse.getEmail());
            userStmt.setString(6, nurse.getPhoneNumber());
            userStmt.setString(7, nurse.getPasswordHash());
            userStmt.setString(8, nurse.getGender());
            userStmt.setBoolean(9, nurse.isActive());
            userStmt.setString(10, nurse.getCnic()); // WHERE clause

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update user record - nurse not found", null);
            }

            // Update NURSE table
            PreparedStatement nurseStmt = conn.prepareStatement(nurseSql);
            nurseStmt.setInt(1, nurse.getDepartmentID());
            nurseStmt.setString(2, nurse.getShift());
            nurseStmt.setString(3, nurse.getCnic()); // WHERE clause

            int nurseRowsAffected = nurseStmt.executeUpdate();
            if (nurseRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update nurse record", null);
            }

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Nurse updated successfully", nurse);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error updating nurse: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public Response<List<Nurse>> getAvailableNurses() {
        List<Nurse> nurses = new ArrayList<>();
        String sql = """
            SELECT n.NURSE_ID, n.USER_ID, n.DEPARTMENT_ID, n.SHIFT,
                   u.FIRST_NAME, u.LAST_NAME, u.EMAIL_ADDRESS, u.PHONE_NUMBER
            FROM NURSE n
            JOIN USERS u ON n.USER_ID = u.USER_ID
            WHERE u.IS_ACTIVE = 1
            ORDER BY u.FIRST_NAME ASC
            """;

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Nurse nurse = new Nurse();
                nurse.setNurseID(rs.getInt("NURSE_ID"));
                nurse.setUserID(rs.getInt("USER_ID"));
                nurse.setDepartmentID(rs.getInt("DEPARTMENT_ID"));
                nurse.setShift(rs.getString("SHIFT"));
                // Use inherited User fields
                nurse.setFirstName(rs.getString("FIRST_NAME"));
                nurse.setLastName(rs.getString("LAST_NAME"));
                nurse.setEmail(rs.getString("EMAIL_ADDRESS"));
                nurse.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                nurses.add(nurse);
            }
            return new Response<>(true, "Available nurses retrieved successfully", nurses);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }


}
