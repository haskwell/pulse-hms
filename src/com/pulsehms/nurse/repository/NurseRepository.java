package com.pulsehms.nurse.repository;

import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.DBConnection;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class NurseRepository {

    private final Connection conn;

    public NurseRepository() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }

    public Response<List<NursePatientAssignment>> getMyAssignedPatients() {
        int nurseId = Session.getCurrentNurse().getNurseID();
        List<NursePatientAssignment> assignments = new ArrayList<>();
        
        String sql = """
            SELECT 
                npa.ASSIGNMENT_ID,
                npa.ASSIGNED_BY,
                npa.NURSE_ID,
                npa.PATIENT_ID,
                npa.BED_ID,
                npa.IS_ACTIVE,
                npa.START_DATE,
                npa.END_DATE,
                CONCAT(pu.FIRST_NAME, ' ', pu.LAST_NAME) AS PATIENT_NAME,
                b.LOCATION AS BED_LOCATION,
                CONCAT(u.FIRST_NAME, ' ', u.LAST_NAME) AS ASSIGNED_BY_NAME
            FROM NURSE_PATIENT_ASSIGNMENT npa
            JOIN PATIENT p ON npa.PATIENT_ID = p.PATIENT_ID
            JOIN USERS pu ON p.USER_ID = pu.USER_ID
            JOIN BED b ON npa.BED_ID = b.BED_ID
            JOIN USERS u ON npa.ASSIGNED_BY = u.USER_ID
            WHERE npa.NURSE_ID = ? AND npa.IS_ACTIVE = 1
            ORDER BY npa.START_DATE DESC
            """;
        
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, nurseId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                NursePatientAssignment assignment = new NursePatientAssignment();
                assignment.setAssignmentId(rs.getInt("ASSIGNMENT_ID"));
                assignment.setAssignedBy(rs.getInt("ASSIGNED_BY"));
                assignment.setNurseId(rs.getInt("NURSE_ID"));
                assignment.setPatientId(rs.getInt("PATIENT_ID"));
                assignment.setBedId(rs.getInt("BED_ID"));
                assignment.setActive(rs.getBoolean("IS_ACTIVE"));
                assignment.setStartDate(rs.getDate("START_DATE").toLocalDate());
                assignment.setEndDate(rs.getDate("END_DATE") != null ? rs.getDate("END_DATE").toLocalDate() : null);
                assignment.setPatientName(rs.getString("PATIENT_NAME"));
                assignment.setBedLocation(rs.getString("BED_LOCATION"));
                assignment.setAssignedByName(rs.getString("ASSIGNED_BY_NAME"));
                assignments.add(assignment);
            }
            return new Response<>(true, "Assigned patients retrieved successfully", assignments);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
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

    public Response<List<PatientWithBed>> getAdmittedPatientsWithoutNurse() {
        List<PatientWithBed> patients = new ArrayList<>();
        String sql = """
            SELECT p.PATIENT_ID, p.USER_ID, p.DOB, p.BLOOD_GROUP, 
                   u.FIRST_NAME, u.LAST_NAME, u.PHONE_NUMBER,
                   b.LOCATION AS BED_LOCATION
            FROM PATIENT p
            JOIN USERS u ON p.USER_ID = u.USER_ID
            JOIN ADMISSION_DISCHARGE_REQUEST adr ON p.PATIENT_ID = adr.PATIENT_ID
            JOIN BED b ON adr.BED_ID = b.BED_ID
            WHERE adr.ORDER_STATUS = 'Approved' 
              AND adr.ORDER_TYPE = 'Admission'
              AND b.STATUS = 'Occupied'
              AND NOT EXISTS (
                  SELECT 1 FROM NURSE_PATIENT_ASSIGNMENT npa 
                  WHERE npa.PATIENT_ID = p.PATIENT_ID AND npa.IS_ACTIVE = 1
              )
            ORDER BY adr.PROCESSED_AT DESC
            """;
        
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                PatientWithBed patient = new PatientWithBed();
                patient.setPatientId(rs.getInt("PATIENT_ID"));
                patient.setUserId(rs.getInt("USER_ID"));
                patient.setFirstName(rs.getString("FIRST_NAME"));
                patient.setLastName(rs.getString("LAST_NAME"));
                patient.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                patient.setBedLocation(rs.getString("BED_LOCATION"));
                patients.add(patient);
            }
            return new Response<>(true, "Admitted patients without nurse retrieved successfully", patients);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<List<PatientWithBed>> getMyAssignedPatientsAsPatient() {
        int nurseId = Session.getCurrentNurse().getNurseID();
        List<PatientWithBed> patients = new ArrayList<>();
        String sql = """
            SELECT p.PATIENT_ID, p.USER_ID, p.DOB, p.BLOOD_GROUP, 
                   u.FIRST_NAME, u.LAST_NAME, u.PHONE_NUMBER, u.GENDER,
                   b.LOCATION AS BED_LOCATION
            FROM NURSE_PATIENT_ASSIGNMENT npa
            JOIN PATIENT p ON npa.PATIENT_ID = p.PATIENT_ID
            JOIN USERS u ON p.USER_ID = u.USER_ID
            JOIN BED b ON npa.BED_ID = b.BED_ID
            WHERE npa.NURSE_ID = ? AND npa.IS_ACTIVE = 1
            ORDER BY npa.START_DATE DESC
            """;
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, nurseId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                PatientWithBed patient = new PatientWithBed();
                patient.setPatientId(rs.getInt("PATIENT_ID"));
                patient.setUserId(rs.getInt("USER_ID"));
                patient.setFirstName(rs.getString("FIRST_NAME"));
                patient.setLastName(rs.getString("LAST_NAME"));
                patient.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                patient.setBedLocation(rs.getString("BED_LOCATION"));
                patient.setDob(rs.getDate("DOB") != null ? rs.getDate("DOB").toLocalDate() : null);
                patient.setGender(rs.getString("GENDER"));
                patients.add(patient);
            }
            rs.close();
            stmt.close();
            return new Response<>(true, "Assigned patients retrieved successfully", patients);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<Void> assignNurseToPatient(int nurseId, int patientId, int bedId) {
        int staffId = Session.getCurrentStaff().getStaffID();
        
        // First, deactivate any existing assignments for this patient
        String deactivateSql = """
            UPDATE NURSE_PATIENT_ASSIGNMENT 
            SET IS_ACTIVE = 0, END_DATE = CURDATE()
            WHERE PATIENT_ID = ? AND IS_ACTIVE = 1
            """;
        
        // Then insert new assignment
        String insertSql = """
            INSERT INTO NURSE_PATIENT_ASSIGNMENT 
            (ASSIGNED_BY, NURSE_ID, PATIENT_ID, BED_ID, IS_ACTIVE, START_DATE)
            VALUES (?, ?, ?, ?, 1, CURDATE())
            """;
        
        try {
            conn.setAutoCommit(false);
            
            // Deactivate existing assignments
            PreparedStatement deactivateStmt = conn.prepareStatement(deactivateSql);
            deactivateStmt.setInt(1, patientId);
            deactivateStmt.executeUpdate();
            
            // Insert new assignment
            PreparedStatement insertStmt = conn.prepareStatement(insertSql);
            insertStmt.setInt(1, staffId);
            insertStmt.setInt(2, nurseId);
            insertStmt.setInt(3, patientId);
            insertStmt.setInt(4, bedId);
            int rows = insertStmt.executeUpdate();
            if (rows > 0) {
                conn.commit();
                return new Response<>(true, "Nurse assigned to patient successfully", null);
            } else {
                conn.rollback();
                return new Response<>(false, "Failed to assign nurse to patient", null);
            }
            
        } catch (Exception e) {
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }

    public Response<Void> removeNurseAssignment(int assignmentId) {
        String sql = """
            UPDATE NURSE_PATIENT_ASSIGNMENT 
            SET IS_ACTIVE = 0, END_DATE = CURDATE()
            WHERE ASSIGNMENT_ID = ?
            """;
        
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, assignmentId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                return new Response<>(true, "Nurse assignment removed successfully", null);
            } else {
                return new Response<>(false, "Assignment not found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
}
