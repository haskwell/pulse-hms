package com.pulsehms.auth.repository;

import com.pulsehms.shared.model.User;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.Nurse;
import com.pulsehms.shared.model.Staff;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthRepository {

    private final Connection conn;

    public AuthRepository() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }

    public User findByUsername(String username) {
        String baseQuery = "SELECT * FROM USERS WHERE USERNAME = ?";
        
        try {
            PreparedStatement stmt = conn.prepareStatement(baseQuery);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String role = rs.getString("ROLE");
                
                // Create appropriate object based on role
                switch (role) {
                    case "Doctor":
                        return createDoctorFromResultSet(rs);
                    case "Nurse":
                        return createNurseFromResultSet(rs);
                    case "Staff":
                        return createStaffFromResultSet(rs);
                    case "Patient":
                        return createPatientFromResultSet(rs);
                    default:
                        return createUserFromResultSet(rs); // For Admin
                }
            }

        } catch (Exception e) {
            System.out.println("DB error: " + e.getMessage());
        }

        return null;
    }
    
    // Helper method to map base user fields
    private void mapUserFields(ResultSet rs, User user) throws Exception {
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
    }
    
    // Helper methods to create full objects
    private Doctor createDoctorFromResultSet(ResultSet userRs) throws Exception {
        Doctor doctor = new Doctor();
        // Set base User fields
        mapUserFields(userRs, doctor);
        
        // Fetch and set Doctor-specific fields
        String doctorQuery = "SELECT * FROM DOCTOR WHERE USER_ID = ?";
        PreparedStatement doctorStmt = conn.prepareStatement(doctorQuery);
        doctorStmt.setInt(1, userRs.getInt("USER_ID"));
        ResultSet doctorRs = doctorStmt.executeQuery();
        
        if (doctorRs.next()) {
            doctor.setDoctorID(doctorRs.getInt("DOCTOR_ID"));
            doctor.setDepartmentID(doctorRs.getInt("DEPARTMENT_ID"));
            doctor.setSpecialization(doctorRs.getString("SPECIALIZATION"));
            doctor.setQualification(doctorRs.getString("QUALIFICATION"));
            doctor.setAboutMe(doctorRs.getString("ABOUT_ME"));
            doctor.setConsultationFee(doctorRs.getDouble("CONSULTATION_FEE"));
            doctor.setRating(doctorRs.getDouble("RATING"));
        }
        
        doctorRs.close();
        doctorStmt.close();
        return doctor;
    }
    
    private Nurse createNurseFromResultSet(ResultSet userRs) throws Exception {
        Nurse nurse = new Nurse();
        // Set base User fields
        mapUserFields(userRs, nurse);
        
        // Fetch and set Nurse-specific fields
        String nurseQuery = "SELECT * FROM NURSE WHERE USER_ID = ?";
        PreparedStatement nurseStmt = conn.prepareStatement(nurseQuery);
        nurseStmt.setInt(1, userRs.getInt("USER_ID"));
        ResultSet nurseRs = nurseStmt.executeQuery();
        
        if (nurseRs.next()) {
            nurse.setNurseID(nurseRs.getInt("NURSE_ID"));
            nurse.setDepartmentID(nurseRs.getInt("DEPARTMENT_ID"));
            nurse.setShift(nurseRs.getString("SHIFT"));
        }
        
        nurseRs.close();
        nurseStmt.close();
        return nurse;
    }
    
    private Staff createStaffFromResultSet(ResultSet userRs) throws Exception {
        Staff staff = new Staff();
        // Set base User fields
        mapUserFields(userRs, staff);
        
        // Fetch and set Staff-specific fields
        String staffQuery = "SELECT * FROM STAFF WHERE USER_ID = ?";
        PreparedStatement staffStmt = conn.prepareStatement(staffQuery);
        staffStmt.setInt(1, userRs.getInt("USER_ID"));
        ResultSet staffRs = staffStmt.executeQuery();
        
        if (staffRs.next()) {
            staff.setStaffID(staffRs.getInt("STAFF_ID"));
            staff.setDepartmentID(staffRs.getInt("DEPARTMENT_ID"));
            staff.setShift(staffRs.getString("SHIFT"));
        }
        
        staffRs.close();
        staffStmt.close();
        return staff;
    }
    
    private Patient createPatientFromResultSet(ResultSet userRs) throws Exception {
        Patient patient = new Patient();
        // Set base User fields
        mapUserFields(userRs, patient);
        
        // Fetch and set Patient-specific fields
        String patientQuery = "SELECT * FROM PATIENT WHERE USER_ID = ?";
        PreparedStatement patientStmt = conn.prepareStatement(patientQuery);
        patientStmt.setInt(1, userRs.getInt("USER_ID"));
        ResultSet patientRs = patientStmt.executeQuery();
        
        if (patientRs.next()) {
            patient.setPatientID(patientRs.getInt("PATIENT_ID"));
            patient.setDob(patientRs.getDate("DOB").toLocalDate());
            patient.setBloodGroup(patientRs.getString("BLOOD_GROUP"));
            patient.setAddress(patientRs.getString("ADDRESS"));
            patient.setCity(patientRs.getString("CITY"));
            patient.setEmergencyName(patientRs.getString("EMERGENCY_NAME"));
            patient.setEmergencyPhone(patientRs.getString("EMERGENCY_PHONE"));
            patient.setHeightCm(patientRs.getDouble("HEIGHT_CM"));
            patient.setWeightKg(patientRs.getDouble("WEIGHT_KG"));
            patient.setAllergies(patientRs.getString("ALLERGIES"));
            patient.setDiseases(patientRs.getString("DISEASES"));
            patient.setMedications(patientRs.getString("MEDICATIONS"));
        }
        
        patientRs.close();
        patientStmt.close();
        return patient;
    }
    
    private User createUserFromResultSet(ResultSet rs) throws Exception {
        User user = new User();
        mapUserFields(rs, user);
        return user;
    }

}
