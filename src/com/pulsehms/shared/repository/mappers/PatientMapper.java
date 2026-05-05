package com.pulsehms.shared.repository.mappers;

import com.pulsehms.shared.model.Patient;
import java.sql.ResultSet;

public class PatientMapper {

    public static Patient map(ResultSet rs) throws Exception {
        Patient patient = new Patient();
        patient.setUserID(rs.getInt("USER_ID"));
        patient.setUsername(rs.getString("USERNAME"));
        patient.setFirstName(rs.getString("FIRST_NAME"));
        patient.setLastName(rs.getString("LAST_NAME"));
        patient.setCnic(rs.getString("CNIC"));
        patient.setEmail(rs.getString("EMAIL_ADDRESS"));
        patient.setPhoneNumber(rs.getString("PHONE_NUMBER"));
        patient.setPasswordHash(rs.getString("PASSWORD_HASH"));
        patient.setGender(rs.getString("GENDER"));
        patient.setRole(rs.getString("ROLE"));
        patient.setActive(rs.getBoolean("IS_ACTIVE"));
        patient.setDateCreated(rs.getTimestamp("CREATED_DATE").toLocalDateTime());
        patient.setPatientID(rs.getInt("PATIENT_ID"));
        patient.setDob(rs.getDate("DOB") != null ? rs.getDate("DOB").toLocalDate() : null);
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
        return patient;
    }
}