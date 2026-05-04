package com.pulsehms.patient.repository;

import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.Appointment;
import com.pulsehms.shared.model.DoctorSlot;
import com.pulsehms.shared.util.Session;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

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
    public Response<List<Doctor>> searchDoctors(String speciality, String name) {
        List<Doctor> doctors = new ArrayList<>();
        StringBuilder query = new StringBuilder("""
        SELECT D.DOCTOR_ID, D.SPECIALIZATION, D.ABOUT_ME, D.QUALIFICATION, D.RATING, D.CONSULTATION_FEE,
               U.USER_ID, U.FIRST_NAME, U.LAST_NAME
        FROM DOCTOR D
        JOIN USERS U ON D.USER_ID = U.USER_ID
        WHERE 1=1
        """);
        if (speciality != null && !speciality.trim().isEmpty())
            query.append(" AND D.SPECIALIZATION = ?");
        if (name != null && !name.trim().isEmpty())
            query.append(" AND CONCAT(U.FIRST_NAME, ' ', U.LAST_NAME) LIKE ?");
        try {
            PreparedStatement stmt = conn.prepareStatement(query.toString());
            int idx = 1;
            if (speciality != null && !speciality.trim().isEmpty())
                stmt.setString(idx++, speciality);
            if (name != null && !name.trim().isEmpty())
                stmt.setString(idx++, "%" + name + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Doctor d = new Doctor();
                d.setDoctorID(rs.getInt("DOCTOR_ID"));
                d.setSpecialization(rs.getString("SPECIALIZATION"));
                d.setAboutMe(rs.getString("ABOUT_ME"));
                d.setQualification(rs.getString("QUALIFICATION"));
                d.setRating(rs.getDouble("RATING"));
                d.setConsultationFee(rs.getDouble("CONSULTATION_FEE"));
                d.setFirstName(rs.getString("FIRST_NAME"));
                d.setLastName(rs.getString("LAST_NAME"));
                doctors.add(d);
            }
            return new Response<>(true, "Doctors fetched.", doctors);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, e.getMessage(), null);
        }
    }

    public Response<List<DoctorSlot>> getAvailableSlots(int doctorID, String date) {
        List<DoctorSlot> slots = new ArrayList<>();
        StringBuilder query = new StringBuilder("""
        SELECT SLOT_ID, DOCTOR_ID, START_TIME, END_TIME, DATE
        FROM DOCTOR_SLOTS
        WHERE DOCTOR_ID = ? AND IS_BOOKED = 0
        """);
        if (date != null && !date.trim().isEmpty())
            query.append(" AND DATE = ?");
        try {
            PreparedStatement stmt = conn.prepareStatement(query.toString());
            stmt.setInt(1, doctorID);
            if (date != null && !date.trim().isEmpty())
                stmt.setDate(2, Date.valueOf(LocalDate.parse(date)));
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                DoctorSlot slot = new DoctorSlot();
                slot.setSlotID(rs.getInt("SLOT_ID"));
                slot.setDoctorID(rs.getInt("DOCTOR_ID"));
                slot.setStartTime(rs.getTime("START_TIME").toLocalTime());
                slot.setEndTime(rs.getTime("END_TIME").toLocalTime());
                slot.setDate(rs.getDate("DATE").toLocalDate());
                slots.add(slot);
            }
            return new Response<>(true, "Slots fetched.", slots);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, e.getMessage(), null);
        }
    }

    public Response<Void> bookAppointment(int doctorID, int slotID) {
        int userID = Session.getCurrentUser().getUserID();
        String getPatientID = "SELECT PATIENT_ID FROM PATIENT WHERE USER_ID = ?";
        String insertAppointment = """
        INSERT INTO APPOINTMENT (SLOT_ID, DOCTOR_ID, PATIENT_ID, BOOKED_BY)
        VALUES (?, ?, ?, ?)
        """;
        String markSlotBooked = "UPDATE DOCTOR_SLOTS SET IS_BOOKED = 1 WHERE SLOT_ID = ?";
        try {
            conn.setAutoCommit(false);
            PreparedStatement ps = conn.prepareStatement(getPatientID);
            ps.setInt(1, userID);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) { conn.rollback(); return new Response<>(false, "Patient not found.", null); }
            int patientID = rs.getInt("PATIENT_ID");

            PreparedStatement apptStmt = conn.prepareStatement(insertAppointment);
            apptStmt.setInt(1, slotID);
            apptStmt.setInt(2, doctorID);
            apptStmt.setInt(3, patientID);
            apptStmt.setInt(4, userID);
            apptStmt.executeUpdate();

            PreparedStatement slotStmt = conn.prepareStatement(markSlotBooked);
            slotStmt.setInt(1, slotID);
            slotStmt.executeUpdate();

            conn.commit();
            return new Response<>(true, "Appointment booked successfully.", null);
        } catch (Exception e) {
            e.printStackTrace();
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }

    public Response<Void> bookAppointment(int doctorID, int slotID, int patientID, int bookedByUserID) {
        String insertAppointment = """
        INSERT INTO APPOINTMENT (SLOT_ID, DOCTOR_ID, PATIENT_ID, BOOKED_BY)
        VALUES (?, ?, ?, ?)
        """;
        String markSlotBooked = "UPDATE DOCTOR_SLOTS SET IS_BOOKED = 1 WHERE SLOT_ID = ?";
        try {
            conn.setAutoCommit(false);

            PreparedStatement apptStmt = conn.prepareStatement(insertAppointment);
            apptStmt.setInt(1, slotID);
            apptStmt.setInt(2, doctorID);
            apptStmt.setInt(3, patientID);
            apptStmt.setInt(4, bookedByUserID);
            apptStmt.executeUpdate();

            PreparedStatement slotStmt = conn.prepareStatement(markSlotBooked);
            slotStmt.setInt(1, slotID);
            slotStmt.executeUpdate();

            conn.commit();
            return new Response<>(true, "Appointment booked successfully.", null);
        } catch (Exception e) {
            e.printStackTrace();
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }

    public Response<Void> cancelAppointment(int appointmentID) {
        String updateAppointment = "UPDATE APPOINTMENT SET STATUS = 'Cancelled' WHERE APPOINTMENT_ID = ?";
        String freeSlot = """
        UPDATE DOCTOR_SLOTS SET IS_BOOKED = 0
        WHERE SLOT_ID = (SELECT SLOT_ID FROM APPOINTMENT WHERE APPOINTMENT_ID = ?)
        """;
        try {
            conn.setAutoCommit(false);
            PreparedStatement freeStmt = conn.prepareStatement(freeSlot);
            freeStmt.setInt(1, appointmentID);
            freeStmt.executeUpdate();

            PreparedStatement cancelStmt = conn.prepareStatement(updateAppointment);
            cancelStmt.setInt(1, appointmentID);
            cancelStmt.executeUpdate();

            conn.commit();
            return new Response<>(true, "Appointment cancelled.", null);
        } catch (Exception e) {
            e.printStackTrace();
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }

    public Response<List<String>> getSpecialities() {
        List<String> specialities = new ArrayList<>();
        String query = "SELECT DISTINCT SPECIALIZATION FROM DOCTOR ORDER BY SPECIALIZATION";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                specialities.add(rs.getString("SPECIALIZATION"));
            }
            return new Response<>(true, "Specialities fetched.", specialities);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, e.getMessage(), null);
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

    public Response<List<Appointment>> getMyAppointments() {
        int userID = Session.getCurrentUser().getUserID();
        List<Appointment> appointments = new ArrayList<>();
        String query = """
            SELECT A.APPOINTMENT_ID, A.SLOT_ID, A.DOCTOR_ID, A.STATUS,
                   CONCAT(U.FIRST_NAME, ' ', U.LAST_NAME) AS DOCTOR_NAME,
                   D.SPECIALIZATION AS SPECIALITY,
                   DATE_FORMAT(DS.DATE, '%Y-%m-%d') AS DATE,
                   DATE_FORMAT(DS.START_TIME, '%H:%i:%s') AS TIME
            FROM APPOINTMENT A
            JOIN DOCTOR D ON A.DOCTOR_ID = D.DOCTOR_ID
            JOIN USERS U ON D.USER_ID = U.USER_ID
            JOIN DOCTOR_SLOTS DS ON A.SLOT_ID = DS.SLOT_ID
            WHERE A.PATIENT_ID = (SELECT PATIENT_ID FROM PATIENT WHERE USER_ID = ?)
            ORDER BY A.APPOINTMENT_ID DESC
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, userID);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setAppointmentID(rs.getInt("APPOINTMENT_ID"));
                appointment.setSlotID(rs.getInt("SLOT_ID"));
                appointment.setDoctorID(rs.getInt("DOCTOR_ID"));
                appointment.setStatus(rs.getString("STATUS"));
                appointment.setDoctorName(rs.getString("DOCTOR_NAME"));
                appointment.setSpeciality(rs.getString("SPECIALITY"));
                appointment.setDate(rs.getString("DATE"));
                appointment.setTime(rs.getString("TIME"));
                appointments.add(appointment);
            }
            return new Response<>(true, "Appointments fetched.", appointments);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, e.getMessage(), null);
        }
    }
}
