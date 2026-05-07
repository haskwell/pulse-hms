package com.pulsehms.shared.repository.repositories;

import com.pulsehms.shared.model.Staff;
import com.pulsehms.shared.repository.interfaces.IStaffRepository;
import com.pulsehms.shared.repository.mappers.StaffMapper;
import com.pulsehms.shared.util.Response;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StaffRepository extends BaseRepository implements IStaffRepository {

    public StaffRepository(){
        super();
    }

    public Response<List<Staff>> getAllStaff() {
        String query = "SELECT u.*, s.* FROM USERS u JOIN STAFF s ON u.USER_ID = s.USER_ID";
        List<Staff> staff = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Staff staffMember = StaffMapper.map(rs);
                staff.add(staffMember);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Staff fetched", staff);
    }
    public Response<List<Staff>> searchStaff(String query) {
        String sql = "SELECT u.*, s.* FROM USERS u JOIN STAFF s ON u.USER_ID = s.USER_ID " +
                "WHERE u.USERNAME LIKE ? OR u.FIRST_NAME LIKE ? OR u.LAST_NAME LIKE ? OR " +
                "u.CNIC LIKE ? OR u.EMAIL_ADDRESS LIKE ? OR u.PHONE_NUMBER LIKE ? OR " +
                "s.SHIFT LIKE ?";
        List<Staff> staff = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            String searchPattern = "%" + query + "%";
            for (int i = 1; i <= 7; i++) {
                stmt.setString(i, searchPattern);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Staff staffMember = StaffMapper.map(rs);
                staff.add(staffMember);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Staff searched", staff);
    }
    public Response<Staff> addStaff(Staff staff) {
        String userSql = "INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, " +
                "PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE, CREATED_DATE) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        String staffSql = "INSERT INTO STAFF (USER_ID, DEPARTMENT_ID, SHIFT) VALUES (?, ?, ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Insert into USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql, PreparedStatement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, staff.getUsername());
            userStmt.setString(2, staff.getFirstName());
            userStmt.setString(3, staff.getLastName());
            userStmt.setString(4, staff.getCnic());
            userStmt.setString(5, staff.getEmail());
            userStmt.setString(6, staff.getPhoneNumber());
            userStmt.setString(7, staff.getPasswordHash());
            userStmt.setString(8, staff.getGender());
            userStmt.setString(9, staff.getRole());
            userStmt.setBoolean(10, staff.isActive());

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert user record", null);
            }

            // Get generated USER_ID
            ResultSet generatedKeys = userStmt.getGeneratedKeys();
            if (!generatedKeys.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated user ID", null);
            }
            int userId = generatedKeys.getInt(1);

            // Insert into STAFF table
            PreparedStatement staffStmt = conn.prepareStatement(staffSql);
            staffStmt.setInt(1, userId);
            staffStmt.setInt(2, staff.getDepartmentID());
            staffStmt.setString(3, staff.getShift());

            int staffRowsAffected = staffStmt.executeUpdate();
            if (staffRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert staff record", null);
            }

            ResultSet generatedKeysStaff = staffStmt.getGeneratedKeys();
            if (!generatedKeysStaff.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated staff ID", null);
            }
            int staffId = generatedKeysStaff.getInt(1);
            staff.setStaffID(staffId);
            staff.setUserID(userId);

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Staff added successfully", staff);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error adding staff: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public Response<Staff> updateStaff(Staff staff) {
        String userSql = "UPDATE USERS SET USERNAME = ?, FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                "PHONE_NUMBER = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String staffSql = "UPDATE STAFF SET DEPARTMENT_ID = ?, SHIFT = ? WHERE USER_ID IN " +
                "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, staff.getUsername());
            userStmt.setString(2, staff.getFirstName());
            userStmt.setString(3, staff.getLastName());
            userStmt.setString(4, staff.getCnic());
            userStmt.setString(5, staff.getEmail());
            userStmt.setString(6, staff.getPhoneNumber());
            userStmt.setString(7, staff.getGender());
            userStmt.setBoolean(8, staff.isActive());
            userStmt.setString(9, staff.getCnic()); // WHERE clause

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update user record - staff not found", null);
            }

            // Update STAFF table
            PreparedStatement staffStmt = conn.prepareStatement(staffSql);
            staffStmt.setInt(1, staff.getDepartmentID());
            staffStmt.setString(2, staff.getShift());
            staffStmt.setString(3, staff.getCnic()); // WHERE clause

            int staffRowsAffected = staffStmt.executeUpdate();
            if (staffRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update staff record", null);
            }

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Staff updated successfully", staff);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error updating staff: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
