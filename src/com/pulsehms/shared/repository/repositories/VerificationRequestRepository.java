package com.pulsehms.shared.repository.repositories;

import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.VerificationRequest;
import com.pulsehms.shared.repository.interfaces.IVerificationRequestRepository;
import com.pulsehms.shared.repository.mappers.VerificationRequestMapper;
import com.pulsehms.shared.util.Response;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VerificationRequestRepository extends BaseRepository implements IVerificationRequestRepository {

    public VerificationRequestRepository(){
        super();
    }

    public Response<VerificationRequest> getRequestByID(int requestID){
        String sql = "SELECT * FROM VERIFICATION_REQUEST WHERE REQUEST_ID = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, requestID);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                VerificationRequest request = VerificationRequestMapper.map(rs);
                return new Response<>(true, "Request fetched", request);
            }
            else{
                return new Response<>(false, "Request not found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Error fetching request: " + e.getMessage(), null);
        }
    }
    public Response<List<VerificationRequest>> getAllRequests() {

        String sql = """
            SELECT VR.*, U.FIRST_NAME, U.LAST_NAME
            FROM VERIFICATION_REQUEST VR
            JOIN DOCTOR D ON VR.DOCTOR_ID = D.DOCTOR_ID
            JOIN USERS U ON D.USER_ID = U.USER_ID
            ORDER BY VR.SUBMITTED_DATE DESC
            """;

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            List<VerificationRequest> requests = new ArrayList<>();

            while (rs.next()) {
                VerificationRequest vr = VerificationRequestMapper.map(rs);
                vr.setDoctorName(rs.getString("FIRST_NAME") + " " + rs.getString("LAST_NAME"));
                requests.add(vr);
            }

            return new Response<>(true, "Requests fetched successfully", requests);

        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<List<VerificationRequest>> searchRequests(String query) {
        String sql = """
            SELECT VR.*, U.FIRST_NAME, U.LAST_NAME
            FROM VERIFICATION_REQUEST VR
            JOIN DOCTOR D ON VR.DOCTOR_ID = D.DOCTOR_ID
            JOIN USERS U ON D.USER_ID = U.USER_ID
            WHERE U.FIRST_NAME LIKE ? OR U.LAST_NAME LIKE ?
            ORDER BY VR.SUBMITTED_DATE DESC
            """;

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            String searchPattern = "%" + query + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            ResultSet rs = stmt.executeQuery();
            List<VerificationRequest> requests = new ArrayList<>();

            while (rs.next()) {
                VerificationRequest vr = VerificationRequestMapper.map(rs);
                vr.setDoctorName(rs.getString("FIRST_NAME") + " " + rs.getString("LAST_NAME"));
                requests.add(vr);
            }

            return new Response<>(true, "Search completed successfully", requests);

        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<Void> approveRequest(int requestID, int adminID, int doctorID) {
        String sql = "UPDATE VERIFICATION_REQUEST SET REQUEST_STATUS = 'Approved', REVIEWED_BY = ?, REVIEWED_DATE = NOW() WHERE REQUEST_ID = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, adminID);
            stmt.setInt(2, requestID);
            int rowsAffected = stmt.executeUpdate();
            if(rowsAffected > 0){
                return new Response<>(true, "Request approved successfully", null);
            }
            else{
                return new Response<>(false, "Request not found or already processed", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<Void> rejectRequest(int requestID, int adminID, String reason) {
        String sql = "UPDATE VERIFICATION_REQUEST SET REQUEST_STATUS = 'Rejected', REJECTION_REASON = ?, REVIEWED_BY = ?, REVIEWED_DATE = NOW() WHERE REQUEST_ID = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, reason);
            stmt.setInt(2, adminID);
            stmt.setInt(3, requestID);
            int rowsAffected = stmt.executeUpdate();
            if(rowsAffected > 0){
                return new Response<>(true, "Request rejected successfully", null);
            }
            else{
                return new Response<>(false, "Request not found or already processed", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<Void> sendVerificationRequest(Doctor updatedDoctor, Doctor currentDoctor) {
        String sql = """
            INSERT INTO VERIFICATION_REQUEST(DOCTOR_ID, SPECIALIZATION, ABOUT_ME, QUALIFICATION, CONSULTATION_FEE,
                                             OLD_SPECIALIZATION, OLD_ABOUT_ME, OLD_QUALIFICATION, OLD_CONSULTATION_FEE)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, updatedDoctor.getDoctorID());
            stmt.setString(2, updatedDoctor.getSpecialization());
            stmt.setString(3, updatedDoctor.getAboutMe());
            stmt.setString(4, updatedDoctor.getQualification());
            stmt.setDouble(5, updatedDoctor.getConsultationFee());
            stmt.setString(6, currentDoctor.getSpecialization());
            stmt.setString(7, currentDoctor.getAboutMe());
            stmt.setString(8, currentDoctor.getQualification());
            stmt.setDouble(9, currentDoctor.getConsultationFee());
            int rows = stmt.executeUpdate();
            if (rows > 0) return new Response<>(true, "Verification request sent successfully", null);
            else return new Response<>(false, "Failed to send verification request", null);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<List<VerificationRequest>> getUnseenVerificationRequests(int doctorID) {

                String selectSql = """
        SELECT REQUEST_ID, REQUEST_STATUS, REJECTION_REASON
        FROM VERIFICATION_REQUEST
        WHERE DOCTOR_ID = ? AND REQUEST_STATUS != 'Pending' AND IS_SEEN = FALSE
        """;
        String updateSql = """
        UPDATE VERIFICATION_REQUEST
        SET IS_SEEN = TRUE
        WHERE DOCTOR_ID = ? AND REQUEST_STATUS != 'Pending' AND IS_SEEN = FALSE
        """;
        try {

            conn.setAutoCommit(false);
            List<VerificationRequest> requests = new ArrayList<>();
            PreparedStatement selectStmt = conn.prepareStatement(selectSql);
            selectStmt.setInt(1, doctorID);
            ResultSet rs = selectStmt.executeQuery();
            while (rs.next()) {
                VerificationRequest vr = new VerificationRequest();
                vr.setRequestID(rs.getInt("REQUEST_ID"));
                vr.setRequestStatus(rs.getString("REQUEST_STATUS"));
                vr.setRejectionReason(rs.getString("REJECTION_REASON"));
                requests.add(vr);
            }
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setInt(1, doctorID);
            updateStmt.executeUpdate();
            conn.commit();
            return new Response<>(true, "Fetched unseen requests", requests);
        } catch (Exception e) {
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception e) { e.printStackTrace(); }
        }
    }
}
