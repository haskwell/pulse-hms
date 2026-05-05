package com.pulsehms.shared.repository.mappers;

import com.pulsehms.shared.model.Nurse;
import java.sql.ResultSet;

public class NurseMapper {

    public static Nurse map(ResultSet rs) throws Exception {
        Nurse nurse = new Nurse();
        nurse.setUserID(rs.getInt("USER_ID"));
        nurse.setUsername(rs.getString("USERNAME"));
        nurse.setFirstName(rs.getString("FIRST_NAME"));
        nurse.setLastName(rs.getString("LAST_NAME"));
        nurse.setCnic(rs.getString("CNIC"));
        nurse.setEmail(rs.getString("EMAIL_ADDRESS"));
        nurse.setPhoneNumber(rs.getString("PHONE_NUMBER"));
        nurse.setPasswordHash(rs.getString("PASSWORD_HASH"));
        nurse.setGender(rs.getString("GENDER"));
        nurse.setRole(rs.getString("ROLE"));
        nurse.setActive(rs.getBoolean("IS_ACTIVE"));
        nurse.setDateCreated(rs.getTimestamp("CREATED_DATE").toLocalDateTime());
        nurse.setNurseID(rs.getInt("NURSE_ID"));
        nurse.setDepartmentID(rs.getInt("DEPARTMENT_ID"));
        nurse.setShift(rs.getString("SHIFT"));
        return nurse;
    }
}