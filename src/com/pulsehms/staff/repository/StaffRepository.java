package com.pulsehms.staff.repository;

import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.DBConnection;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class StaffRepository {

    private final Connection conn;

    public StaffRepository() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }

    public Response<List<Bed>> getAvailableBeds() {
        List<Bed> beds = new ArrayList<>();
        String sql = "SELECT BED_ID, LOCATION, STATUS FROM BED WHERE STATUS = 'Available'";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Bed bed = new Bed(
                    rs.getInt("BED_ID"),
                    rs.getString("LOCATION"),
                    rs.getString("STATUS")
                );
                beds.add(bed);
            }
            return new Response<>(true, "Available beds retrieved successfully", beds);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<List<AdmissionDischargeRequest>> getPendingAdmissionDischargeRequests() {
        List<AdmissionDischargeRequest> requests = new ArrayList<>();
        String sql = """
            SELECT ORDER_ID, PATIENT_ID, DOCTOR_ID, ORDER_TYPE, ORDER_STATUS, REQUESTED_AT
            FROM ADMISSION_DISCHARGE_REQUEST
            WHERE ORDER_STATUS = 'Pending'
            ORDER BY REQUESTED_AT ASC
            """;
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                AdmissionDischargeRequest request = new AdmissionDischargeRequest(
                    rs.getInt("ORDER_ID"),
                    rs.getInt("PATIENT_ID"),
                    rs.getInt("DOCTOR_ID"),
                    rs.getString("ORDER_TYPE"),
                    rs.getString("ORDER_STATUS"),
                    rs.getTimestamp("REQUESTED_AT").toLocalDateTime()
                );
                requests.add(request);
            }
            return new Response<>(true, "Pending requests retrieved successfully", requests);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<Void> processAdmissionRequest(int orderId, int bedId) {
        int staffId = Session.getCurrentStaff().getStaffID();
        
        try {
            conn.setAutoCommit(false);
            
            // Get the request details
            String getRequestSql = "SELECT PATIENT_ID FROM ADMISSION_DISCHARGE_REQUEST WHERE ORDER_ID = ?";
            int patientId;
            try (PreparedStatement stmt = conn.prepareStatement(getRequestSql)) {
                stmt.setInt(1, orderId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    patientId = rs.getInt("PATIENT_ID");
                } else {
                    conn.rollback();
                    return new Response<>(false, "Request not found", null);
                }
            }
            
            // Update bed status to Occupied
            String updateBedSql = "UPDATE BED SET STATUS = 'Occupied' WHERE BED_ID = ?";
            try (PreparedStatement stmt = conn.prepareStatement(updateBedSql)) {
                stmt.setInt(1, bedId);
                stmt.executeUpdate();
            }
            
            // Update request status and bed assignment
            String updateRequestSql = """
                UPDATE ADMISSION_DISCHARGE_REQUEST 
                SET ORDER_STATUS = 'Approved', BED_ID = ?, PROCESSED_BY = ?, PROCESSED_AT = NOW()
                WHERE ORDER_ID = ?
                """;
            try (PreparedStatement stmt = conn.prepareStatement(updateRequestSql)) {
                stmt.setInt(1, bedId);
                stmt.setInt(2, staffId);
                stmt.setInt(3, orderId);
                stmt.executeUpdate();
            }
            
            conn.commit();
            return new Response<>(true, "Admission processed successfully", null);
            
        } catch (Exception e) {
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }

    public Response<Void> processDischargeRequest(int orderId) {
        int staffId = Session.getCurrentStaff().getStaffID();
        
        try {
            conn.setAutoCommit(false);
            
            // Get the request details including bed ID
            String getRequestSql = "SELECT PATIENT_ID, BED_ID FROM ADMISSION_DISCHARGE_REQUEST WHERE ORDER_ID = ?";
            int patientId;
            Integer bedId = null;
            try (PreparedStatement stmt = conn.prepareStatement(getRequestSql)) {
                stmt.setInt(1, orderId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    patientId = rs.getInt("PATIENT_ID");
                    bedId = rs.getInt("BED_ID");
                    if (rs.wasNull()) {
                        bedId = null;
                    }
                } else {
                    conn.rollback();
                    return new Response<>(false, "Request not found", null);
                }
            }
            
            // Update bed status to Available if bed was assigned
            if (bedId != null) {
                String updateBedSql = "UPDATE BED SET STATUS = 'Available' WHERE BED_ID = ?";
                try (PreparedStatement stmt = conn.prepareStatement(updateBedSql)) {
                    stmt.setInt(1, bedId);
                    stmt.executeUpdate();
                }
            }
            
            // Update request status
            String updateRequestSql = """
                UPDATE ADMISSION_DISCHARGE_REQUEST 
                SET ORDER_STATUS = 'Approved', PROCESSED_BY = ?, PROCESSED_AT = NOW()
                WHERE ORDER_ID = ?
                """;
            try (PreparedStatement stmt = conn.prepareStatement(updateRequestSql)) {
                stmt.setInt(1, staffId);
                stmt.setInt(2, orderId);
                stmt.executeUpdate();
            }
            
            conn.commit();
            return new Response<>(true, "Discharge processed successfully", null);
            
        } catch (Exception e) {
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }

    public Response<Void> rejectAdmissionDischargeRequest(int orderId) {
        int staffId = Session.getCurrentStaff().getStaffID();
        String sql = """
            UPDATE ADMISSION_DISCHARGE_REQUEST 
            SET ORDER_STATUS = 'Rejected', PROCESSED_BY = ?, PROCESSED_AT = NOW()
            WHERE ORDER_ID = ?
            """;
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, staffId);
            stmt.setInt(2, orderId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                return new Response<>(true, "Request rejected successfully", null);
            } else {
                return new Response<>(false, "Request not found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
}
