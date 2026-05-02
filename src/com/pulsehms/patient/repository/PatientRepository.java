package com.pulsehms.patient.repository;

import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.util.DBConnection;
import com.pulsehms.shared.util.Response;

import java.sql.*;

public class PatientRepository {

    private final Connection conn;

    public PatientRepository() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }

    public Response<Void> addPatient(Patient patient) {

        String insertUserQuery = """
            INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS,
                               PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, 'Patient')
            """;

        String insertPatientQuery = """
            INSERT INTO PATIENT (USER_ID, DOB, BLOOD_GROUP, ADDRESS, CITY,
                                 EMERGENCY_NAME, EMERGENCY_PHONE, HEIGHT_CM, WEIGHT_KG,
                                 ALLERGIES, DISEASES, MEDICATIONS)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try {
            conn.setAutoCommit(false);

            System.out.println("DEBUG: Inserting user - " + patient.getUsername());

            PreparedStatement userStmt = conn.prepareStatement(
                    insertUserQuery, Statement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, patient.getUsername());
            userStmt.setString(2, patient.getFirstName());
            userStmt.setString(3, patient.getLastName());
            userStmt.setString(4, patient.getCnic());
            userStmt.setString(5, patient.getEmail());
            userStmt.setString(6, patient.getPhoneNumber());
            userStmt.setString(7, patient.getPasswordHash());
            userStmt.setString(8, patient.getGender());

            int userRows = userStmt.executeUpdate();
            System.out.println("DEBUG: USERS rows inserted = " + userRows);

            ResultSet keys = userStmt.getGeneratedKeys();
            int userId = -1;
            if (keys.next()) userId = keys.getInt(1);
            System.out.println("DEBUG: Generated USER_ID = " + userId);

            if (userId == -1) {
                conn.rollback();
                return new Response<>(false, "Failed to retrieve generated user ID.", null);
            }

            PreparedStatement patientStmt = conn.prepareStatement(insertPatientQuery);
            patientStmt.setInt   (1,  userId);
            patientStmt.setDate  (2,  Date.valueOf(patient.getDob()));
            patientStmt.setString(3,  patient.getBloodGroup());
            patientStmt.setString(4,  patient.getAddress());
            patientStmt.setString(5,  patient.getCity());
            patientStmt.setString(6,  patient.getEmergencyName());
            patientStmt.setString(7,  patient.getEmergencyPhone());
            patientStmt.setDouble(8,  patient.getHeightCm());
            patientStmt.setDouble(9,  patient.getWeightKg());
            patientStmt.setString(10, patient.getAllergies());
            patientStmt.setString(11, patient.getDiseases());
            patientStmt.setString(12, patient.getMedications());

            int patientRows = patientStmt.executeUpdate();
            System.out.println("DEBUG: PATIENT rows inserted = " + patientRows);

            conn.commit();
            System.out.println("DEBUG: Transaction committed successfully.");
            return new Response<>(true, "Patient added successfully.", null);

        } catch (Exception e) {
            System.out.println("DEBUG: Exception caught - " + e.getMessage());
            e.printStackTrace();
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }
}
