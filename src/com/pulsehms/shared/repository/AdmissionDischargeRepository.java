package com.pulsehms.shared.repository;

import com.pulsehms.shared.model.AdmissionDischargeRequest;
import com.pulsehms.shared.model.Bed;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AdmissionDischargeRepository extends BaseRepository{

    public AdmissionDischargeRepository() {
        super();
    }

    public Response<Void> submitAdmissionDischargeRequest(int patientId, String orderType, String reason) {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        String sql = """
            INSERT INTO ADMISSION_DISCHARGE_REQUEST (PATIENT_ID, DOCTOR_ID, ORDER_TYPE, ORDER_STATUS)
            VALUES (?, ?, ?, 'Pending')
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            stmt.setInt(2, doctorId);
            stmt.setString(3, orderType);
            int rows = stmt.executeUpdate();
            if (rows > 0) return new Response<>(true, "Request submitted successfully", null);
            else return new Response<>(false, "Failed to submit request", null);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<List<AdmissionDischargeRequest>> getMyAdmissionDischargeRequests() {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        List<AdmissionDischargeRequest> requests = new ArrayList<>();
        String sql = """
            SELECT ORDER_ID, PATIENT_ID, DOCTOR_ID, ORDER_TYPE, ORDER_STATUS, REQUESTED_AT
            FROM ADMISSION_DISCHARGE_REQUEST
            WHERE DOCTOR_ID = ?
            ORDER BY REQUESTED_AT DESC
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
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
            return new Response<>(true, "Requests retrieved successfully", requests);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<String> getPatientBedAssignment(int patientId) {
        String sql = """
            SELECT b.LOCATION
            FROM BED b
            JOIN ADMISSION_DISCHARGE_REQUEST adr ON b.BED_ID = adr.BED_ID
            WHERE adr.PATIENT_ID = ? 
              AND adr.ORDER_STATUS = 'Approved'
              AND adr.ORDER_TYPE = 'Admission'
              AND b.STATUS = 'Occupied'
              AND NOT EXISTS (
                  SELECT 1 FROM ADMISSION_DISCHARGE_REQUEST discharge_req
                  WHERE discharge_req.PATIENT_ID = adr.PATIENT_ID
                    AND discharge_req.ORDER_STATUS = 'Approved'
                    AND discharge_req.ORDER_TYPE = 'Discharge'
                    AND discharge_req.PROCESSED_AT > adr.PROCESSED_AT
              )
            ORDER BY adr.PROCESSED_AT DESC
            LIMIT 1
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String bedLocation = rs.getString("LOCATION");
                return new Response<>(true, "Bed assignment found", bedLocation);
            } else {
                return new Response<>(true, "No bed assignment found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<List<Bed>> getAvailableBeds() {
        List<Bed> beds = new ArrayList<>();
        String sql = "SELECT BED_ID, LOCATION, STATUS FROM BED WHERE STATUS = 'Available'";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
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
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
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
            PreparedStatement getStmt = conn.prepareStatement(getRequestSql);
            getStmt.setInt(1, orderId);
            ResultSet rs = getStmt.executeQuery();
            if (rs.next()) {
                patientId = rs.getInt("PATIENT_ID");
            } else {
                conn.rollback();
                return new Response<>(false, "Request not found", null);
            }

            // Update bed status to Occupied
            String updateBedSql = "UPDATE BED SET STATUS = 'Occupied' WHERE BED_ID = ?";
            PreparedStatement bedStmt = conn.prepareStatement(updateBedSql);
            bedStmt.setInt(1, bedId);
            bedStmt.executeUpdate();

            // Update request status and bed assignment
            String updateRequestSql = """
                UPDATE ADMISSION_DISCHARGE_REQUEST 
                SET ORDER_STATUS = 'Approved', BED_ID = ?, PROCESSED_BY = ?, PROCESSED_AT = NOW()
                WHERE ORDER_ID = ?
                """;
            PreparedStatement reqStmt = conn.prepareStatement(updateRequestSql);
            reqStmt.setInt(1, bedId);
            reqStmt.setInt(2, staffId);
            reqStmt.setInt(3, orderId);
            reqStmt.executeUpdate();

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
            PreparedStatement getStmt = conn.prepareStatement(getRequestSql);
            getStmt.setInt(1, orderId);
            ResultSet rs = getStmt.executeQuery();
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

            // Update bed status to Available if bed was assigned
            if (bedId != null) {
                String updateBedSql = "UPDATE BED SET STATUS = 'Available' WHERE BED_ID = ?";
                PreparedStatement bedStmt = conn.prepareStatement(updateBedSql);
                bedStmt.setInt(1, bedId);
                bedStmt.executeUpdate();
            }

            // Deactivate nurse assignment for this patient
            String deactivateNurseSql = """
                UPDATE NURSE_PATIENT_ASSIGNMENT 
                SET IS_ACTIVE = 0, END_DATE = CURDATE()
                WHERE PATIENT_ID = ? AND IS_ACTIVE = 1
                """;
            PreparedStatement nurseStmt = conn.prepareStatement(deactivateNurseSql);
            nurseStmt.setInt(1, patientId);
            nurseStmt.executeUpdate();

            // Update request status
            String updateRequestSql = """
                UPDATE ADMISSION_DISCHARGE_REQUEST 
                SET ORDER_STATUS = 'Approved', PROCESSED_BY = ?, PROCESSED_AT = NOW()
                WHERE ORDER_ID = ?
                """;
            PreparedStatement reqStmt = conn.prepareStatement(updateRequestSql);
            reqStmt.setInt(1, staffId);
            reqStmt.setInt(2, orderId);
            reqStmt.executeUpdate();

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
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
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
