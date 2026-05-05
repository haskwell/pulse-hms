package com.pulsehms.shared.repository.mappers;

import com.pulsehms.shared.model.Doctor;
import java.sql.ResultSet;

public class DoctorMapper {

    public static Doctor map(ResultSet rs) throws Exception {
        Doctor doctor = new Doctor();
        doctor.setUserID(rs.getInt("USER_ID"));
        doctor.setUsername(rs.getString("USERNAME"));
        doctor.setFirstName(rs.getString("FIRST_NAME"));
        doctor.setLastName(rs.getString("LAST_NAME"));
        doctor.setCnic(rs.getString("CNIC"));
        doctor.setEmail(rs.getString("EMAIL_ADDRESS"));
        doctor.setPhoneNumber(rs.getString("PHONE_NUMBER"));
        doctor.setPasswordHash(rs.getString("PASSWORD_HASH"));
        doctor.setGender(rs.getString("GENDER"));
        doctor.setRole(rs.getString("ROLE"));
        doctor.setActive(rs.getBoolean("IS_ACTIVE"));
        doctor.setDateCreated(rs.getTimestamp("CREATED_DATE").toLocalDateTime());
        doctor.setDoctorID(rs.getInt("DOCTOR_ID"));
        doctor.setDepartmentID(rs.getInt("DEPARTMENT_ID"));
        doctor.setSpecialization(rs.getString("SPECIALIZATION"));
        doctor.setAboutMe(rs.getString("ABOUT_ME"));
        doctor.setQualification(rs.getString("QUALIFICATION"));
        doctor.setRating(rs.getDouble("RATING"));
        doctor.setConsultationFee(rs.getDouble("CONSULTATION_FEE"));
        return doctor;
    }
}