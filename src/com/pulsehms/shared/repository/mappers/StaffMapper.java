package com.pulsehms.shared.repository.mappers;

import com.pulsehms.shared.model.Staff;
import java.sql.ResultSet;

public class StaffMapper {

    public static Staff map(ResultSet rs) throws Exception {
        Staff staff = new Staff();
        staff.setUserID(rs.getInt("USER_ID"));
        staff.setUsername(rs.getString("USERNAME"));
        staff.setFirstName(rs.getString("FIRST_NAME"));
        staff.setLastName(rs.getString("LAST_NAME"));
        staff.setCnic(rs.getString("CNIC"));
        staff.setEmail(rs.getString("EMAIL_ADDRESS"));
        staff.setPhoneNumber(rs.getString("PHONE_NUMBER"));
        staff.setPasswordHash(rs.getString("PASSWORD_HASH"));
        staff.setGender(rs.getString("GENDER"));
        staff.setRole(rs.getString("ROLE"));
        staff.setActive(rs.getBoolean("IS_ACTIVE"));
        staff.setDateCreated(rs.getTimestamp("CREATED_DATE").toLocalDateTime());
        staff.setStaffID(rs.getInt("STAFF_ID"));
        staff.setDepartmentID(rs.getInt("DEPARTMENT_ID"));
        staff.setShift(rs.getString("SHIFT"));
        return staff;
    }
}