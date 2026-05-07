package com.pulsehms.shared.repository.repositories;

import com.pulsehms.shared.model.MedicalRecord;
import com.pulsehms.shared.model.MedicalRecordDetail;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.repository.interfaces.IPatientRepository;
import com.pulsehms.shared.repository.mappers.PatientMapper;
import com.pulsehms.shared.util.Response;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PatientRepository extends BaseRepository implements IPatientRepository {

    public PatientRepository(){
        super();
    }
    public Response<List<Patient>> getAllPatients() {
        String query = "SELECT u.*, p.* FROM USERS u JOIN PATIENT p ON u.USER_ID = p.USER_ID";
        List<Patient> patients = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Patient patient = PatientMapper.map(rs);
                patients.add(patient);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Patients fetched", patients);
    }
    public Response<List<Patient>> searchPatients(String query) {
        String sql = "SELECT u.*, p.* FROM USERS u JOIN PATIENT p ON u.USER_ID = p.USER_ID " +
                "WHERE u.USERNAME LIKE ? OR u.FIRST_NAME LIKE ? OR u.LAST_NAME LIKE ? OR " +
                "u.CNIC LIKE ? OR u.EMAIL_ADDRESS LIKE ? OR u.PHONE_NUMBER LIKE ? OR " +
                "p.BLOOD_GROUP LIKE ? OR p.ADDRESS LIKE ? OR p.CITY LIKE ? OR " +
                "p.EMERGENCY_NAME LIKE ? OR p.EMERGENCY_PHONE LIKE ? OR " +
                "p.ALLERGIES LIKE ? OR p.DISEASES LIKE ? OR p.MEDICATIONS LIKE ?";
        List<Patient> patients = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            String searchPattern = "%" + query + "%";
            for (int i = 1; i <= 14; i++) {
                stmt.setString(i, searchPattern);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Patient patient = PatientMapper.map(rs);
                patients.add(patient);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Patients searched", patients);
    }
    public Response<Void> updatePatient(Patient patient) {
        String userSql = "UPDATE USERS SET USERNAME = ?, FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                "PHONE_NUMBER = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String patientSql = "UPDATE PATIENT SET DOB = ?, BLOOD_GROUP = ?, ADDRESS = ?, CITY = ?, " +
                "EMERGENCY_NAME = ?, EMERGENCY_PHONE = ?, HEIGHT_CM = ?, WEIGHT_KG = ?, " +
                "ALLERGIES = ?, DISEASES = ?, MEDICATIONS = ? WHERE USER_ID IN " +
                "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, patient.getUsername());
            userStmt.setString(2, patient.getFirstName());
            userStmt.setString(3, patient.getLastName());
            userStmt.setString(4, patient.getCnic());
            userStmt.setString(5, patient.getEmail());
            userStmt.setString(6, patient.getPhoneNumber());
            userStmt.setString(7, patient.getGender());
            userStmt.setBoolean(8, patient.isActive());
            userStmt.setString(9, patient.getCnic()); // WHERE clause

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update user record - patient not found", null);
            }

            // Update PATIENT table
            PreparedStatement patientStmt = conn.prepareStatement(patientSql);
            patientStmt.setDate(1, java.sql.Date.valueOf(patient.getDob()));
            patientStmt.setString(2, patient.getBloodGroup());
            patientStmt.setString(3, patient.getAddress());
            patientStmt.setString(4, patient.getCity());
            patientStmt.setString(5, patient.getEmergencyName());
            patientStmt.setString(6, patient.getEmergencyPhone());
            patientStmt.setDouble(7, patient.getHeightCm());
            patientStmt.setDouble(8, patient.getWeightKg());
            patientStmt.setString(9, patient.getAllergies());
            patientStmt.setString(10, patient.getDiseases());
            patientStmt.setString(11, patient.getMedications());
            patientStmt.setString(12, patient.getCnic()); // WHERE clause

            int patientRowsAffected = patientStmt.executeUpdate();
            if (patientRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update patient record", null);
            }

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Patient updated successfully", null);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error updating patient: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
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

        // NEW: auto-create the medical record
        String insertMedicalRecordQuery = """
        INSERT INTO MEDICAL_RECORD (PATIENT_ID, TITLE)
        VALUES (?, ?)
        """;

        try {
            conn.setAutoCommit(false);

            // --- Step 1: Insert into USERS ---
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
            userStmt.executeUpdate();

            ResultSet keys = userStmt.getGeneratedKeys();
            if (!keys.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to retrieve generated user ID.", null);
            }
            int userId = keys.getInt(1);

            // --- Step 2: Insert into PATIENT ---
            PreparedStatement patientStmt = conn.prepareStatement(
                    insertPatientQuery, Statement.RETURN_GENERATED_KEYS);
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
            patientStmt.executeUpdate();

            ResultSet patientKeys = patientStmt.getGeneratedKeys();
            if (!patientKeys.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to retrieve generated patient ID.", null);
            }
            int patientId = patientKeys.getInt(1);

            // --- Step 3: Auto-create Medical Record ---
            PreparedStatement mrStmt = conn.prepareStatement(insertMedicalRecordQuery);
            mrStmt.setInt   (1, patientId);
            mrStmt.setString(2, patient.getFirstName() + " " + patient.getLastName() + "'s Medical Record");
            mrStmt.executeUpdate();

            conn.commit();
            return new Response<>(true, "Patient registered successfully.", null);

        } catch (Exception e) {
            e.printStackTrace();
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }
    public Response<Patient> findPatientByCNIC(String cnic) {
        String query = """
            SELECT P.PATIENT_ID, P.USER_ID, P.DOB, P.BLOOD_GROUP, P.ADDRESS, P.CITY,
                   P.EMERGENCY_NAME, P.EMERGENCY_PHONE, P.HEIGHT_CM, P.WEIGHT_KG,
                   P.ALLERGIES, P.DISEASES, P.MEDICATIONS,
                   U.USERNAME, U.FIRST_NAME, U.LAST_NAME, U.CNIC, U.EMAIL_ADDRESS,
                   U.PHONE_NUMBER, U.GENDER
            FROM PATIENT P
            JOIN USERS U ON P.USER_ID = U.USER_ID
            WHERE U.CNIC = ?
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, cnic);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Patient patient = new Patient();
                patient.setPatientID(rs.getInt("PATIENT_ID"));
                patient.setUserID(rs.getInt("USER_ID"));
                patient.setUsername(rs.getString("USERNAME"));
                patient.setFirstName(rs.getString("FIRST_NAME"));
                patient.setLastName(rs.getString("LAST_NAME"));
                patient.setCnic(rs.getString("CNIC"));
                patient.setEmail(rs.getString("EMAIL_ADDRESS"));
                patient.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                patient.setGender(rs.getString("GENDER"));
                patient.setDob(rs.getDate("DOB").toLocalDate());
                patient.setBloodGroup(rs.getString("BLOOD_GROUP"));
                patient.setAddress(rs.getString("ADDRESS"));
                patient.setCity(rs.getString("CITY"));
                patient.setEmergencyName(rs.getString("EMERGENCY_NAME"));
                patient.setEmergencyPhone(rs.getString("EMERGENCY_PHONE"));
                patient.setHeightCm(rs.getDouble("HEIGHT_CM"));
                patient.setWeightKg(rs.getDouble("WEIGHT_KG"));
                patient.setAllergies(rs.getString("ALLERGIES"));
                patient.setDiseases(rs.getString("DISEASES"));
                patient.setMedications(rs.getString("MEDICATIONS"));
                return new Response<>(true, "Patient found.", patient);
            } else {
                return new Response<>(false, "Patient not found with CNIC: " + cnic, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, e.getMessage(), null);
        }
    }
    public Response<String> getPatientName(int patientId) {
        String sql = """
            SELECT CONCAT(u.FIRST_NAME, ' ', u.LAST_NAME) AS FULL_NAME
            FROM USERS u
            JOIN PATIENT p ON u.USER_ID = p.USER_ID
            WHERE p.PATIENT_ID = ?
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Response<>(true, "Patient name fetched", rs.getString("FULL_NAME"));
            } else {
                return new Response<>(false, "Patient not found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<List<Patient>> getPatients(int doctorId) {
        String sql = """
            SELECT DISTINCT
                p.PATIENT_ID,
                u.FIRST_NAME,
                u.LAST_NAME,
                p.DOB,
                u.GENDER,
                u.PHONE_NUMBER
            FROM PATIENT p
            JOIN USERS u ON p.USER_ID = u.USER_ID
            WHERE (
                -- Patient has scheduled appointments with this doctor
                EXISTS (
                    SELECT 1 FROM APPOINTMENT a 
                    WHERE a.PATIENT_ID = p.PATIENT_ID 
                      AND a.DOCTOR_ID = ? 
                      AND a.STATUS = 'Scheduled'
                )
                OR
                -- Patient is admitted under this doctor
                EXISTS (
                    SELECT 1 FROM ADMISSION_DISCHARGE_REQUEST adr
                    WHERE adr.PATIENT_ID = p.PATIENT_ID
                      AND adr.DOCTOR_ID = ?
                      AND adr.ORDER_STATUS = 'Approved'
                      AND adr.ORDER_TYPE = 'Admission'
                      AND NOT EXISTS (
                          SELECT 1 FROM ADMISSION_DISCHARGE_REQUEST discharge_req
                          WHERE discharge_req.PATIENT_ID = adr.PATIENT_ID
                            AND discharge_req.ORDER_STATUS = 'Approved'
                            AND discharge_req.ORDER_TYPE = 'Discharge'
                            AND discharge_req.PROCESSED_AT > adr.PROCESSED_AT
                      )
                )
            )
            ORDER BY u.FIRST_NAME ASC
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, doctorId);
            stmt.setInt(2, doctorId);
            ResultSet rs = stmt.executeQuery();
            List<Patient> patients = new ArrayList<>();
            while (rs.next()) {
                Patient p = new Patient();
                p.setPatientID(rs.getInt("PATIENT_ID"));
                p.setFirstName(rs.getString("FIRST_NAME"));
                p.setLastName(rs.getString("LAST_NAME"));
                p.setDob(rs.getDate("DOB").toLocalDate());
                p.setGender(rs.getString("GENDER"));
                p.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                patients.add(p);
            }
            return new Response<>(true, "Patients fetched successfully", patients);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<MedicalRecord> getMedicalRecord(int patientID) {
        String recordSql = """
            SELECT RECORD_ID, PATIENT_ID, TITLE, CREATED_AT
            FROM MEDICAL_RECORD
            WHERE PATIENT_ID = ?
            """;
        String detailSql = """
            SELECT RECORD_DETAIL_ID, TYPE, RECORD_ID, CONTENT
            FROM MEDICAL_RECORD_DETAIL
            WHERE RECORD_ID = ?
            """;
        try {
            MedicalRecord record = null;

            PreparedStatement recordStmt = conn.prepareStatement(recordSql);
            recordStmt.setInt(1, patientID);
            ResultSet rs = recordStmt.executeQuery();
            if (rs.next()) {
                record = new MedicalRecord();
                record.setRecordId(rs.getInt("RECORD_ID"));
                record.setPatientId(rs.getInt("PATIENT_ID"));
                record.setTitle(rs.getString("TITLE"));
                record.setCreatedAt(rs.getTimestamp("CREATED_AT").toLocalDateTime());
            }

            if (record == null) {
                return new Response<>(false, "No medical record found for this patient", null);
            }

            PreparedStatement detailStmt = conn.prepareStatement(detailSql);
            detailStmt.setInt(1, record.getRecordId());
            ResultSet detailRs = detailStmt.executeQuery();
            List<MedicalRecordDetail> details = new ArrayList<>();
            while (detailRs.next()) {
                MedicalRecordDetail detail = new MedicalRecordDetail();
                detail.setRecordDetailId(detailRs.getInt("RECORD_DETAIL_ID"));
                detail.setType(MedicalRecordDetail.RecordType.valueOf(detailRs.getString("TYPE")));
                detail.setRecordId(detailRs.getInt("RECORD_ID"));
                detail.setContent(detailRs.getString("CONTENT"));
                details.add(detail);
            }
            record.setDetails(details);

            return new Response<>(true, "Medical record fetched successfully", record);

        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<Void> addMedicalRecordDetail(int patientID, String type, String content) {
        String getRecordIdSql = "SELECT RECORD_ID FROM MEDICAL_RECORD WHERE PATIENT_ID = ?";
        String insertDetailSql = """
            INSERT INTO MEDICAL_RECORD_DETAIL (TYPE, RECORD_ID, CONTENT)
            VALUES (?, ?, ?)
            """;
        try {
            int recordId;
            PreparedStatement getStmt = conn.prepareStatement(getRecordIdSql);
            getStmt.setInt(1, patientID);
            ResultSet rs = getStmt.executeQuery();
            if (!rs.next()) {
                return new Response<>(false, "No medical record found for patient ID " + patientID, null);
            }
            recordId = rs.getInt("RECORD_ID");

            PreparedStatement insertStmt = conn.prepareStatement(insertDetailSql);
            insertStmt.setString(1, type);
            insertStmt.setInt(2, recordId);
            insertStmt.setString(3, content);
            int rows = insertStmt.executeUpdate();
            if (rows > 0) return new Response<>(true, "Record detail added successfully", null);
            else return new Response<>(false, "Failed to add record detail", null);

        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

}
