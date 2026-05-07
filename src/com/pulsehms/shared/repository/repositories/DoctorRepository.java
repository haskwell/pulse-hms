package com.pulsehms.shared.repository.repositories;

import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.repository.interfaces.IDoctorRepository;
import com.pulsehms.shared.repository.mappers.DoctorMapper;
import com.pulsehms.shared.util.Response;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DoctorRepository extends BaseRepository implements IDoctorRepository {

    public DoctorRepository(){
        super();
    }

    public Response<Doctor> getDoctorByID(int doctorID){
        String sql = "SELECT u.*, d.* FROM USERS u JOIN DOCTOR d ON u.USER_ID = d.USER_ID WHERE d.DOCTOR_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, doctorID);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Doctor doctor = DoctorMapper.map(rs);
                return new Response<>(true, "Doctor fetched", doctor);
            } else {
                return new Response<>(false, "Doctor not found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Error fetching doctor: " + e.getMessage(), null);
        }
    }
    public Response<List<Doctor>> getAllDoctors() {
        String query = "SELECT u.*, d.* FROM USERS u JOIN DOCTOR d ON u.USER_ID = d.USER_ID";
        List<Doctor> doctors = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Doctor doctor = DoctorMapper.map(rs);
                doctors.add(doctor);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Doctors fetched", doctors);
    }
    public Response<List<Doctor>> searchDoctors(String query) {
        String sql = "SELECT u.*, d.* FROM USERS u JOIN DOCTOR d ON u.USER_ID = d.USER_ID " +
                "WHERE u.USERNAME LIKE ? OR u.FIRST_NAME LIKE ? OR u.LAST_NAME LIKE ? OR " +
                "u.CNIC LIKE ? OR u.EMAIL_ADDRESS LIKE ? OR u.PHONE_NUMBER LIKE ? OR " +
                "d.SPECIALIZATION LIKE ? OR d.QUALIFICATION LIKE ?";
        List<Doctor> doctors = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            String searchPattern = "%" + query + "%";
            for (int i = 1; i <= 8; i++) {
                stmt.setString(i, searchPattern);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Doctor doctor = DoctorMapper.map(rs);
                doctors.add(doctor);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Doctors searched", doctors);
    }
    public Response<Doctor> addDoctor(Doctor doctor) {
        String userSql = "INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, " +
                "PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE, CREATED_DATE) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        String doctorSql = "INSERT INTO DOCTOR (USER_ID, DEPARTMENT_ID, SPECIALIZATION, QUALIFICATION, " +
                "ABOUT_ME, CONSULTATION_FEE, RATING) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            conn.setAutoCommit(false);

            PreparedStatement userStmt = conn.prepareStatement(userSql, PreparedStatement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, doctor.getUsername());
            userStmt.setString(2, doctor.getFirstName());
            userStmt.setString(3, doctor.getLastName());
            userStmt.setString(4, doctor.getCnic());
            userStmt.setString(5, doctor.getEmail());
            userStmt.setString(6, doctor.getPhoneNumber());
            userStmt.setString(7, doctor.getPasswordHash());
            userStmt.setString(8, doctor.getGender());
            userStmt.setString(9, doctor.getRole());
            userStmt.setBoolean(10, doctor.isActive());

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert user record", null);
            }

            ResultSet generatedKeys = userStmt.getGeneratedKeys();
            if (!generatedKeys.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated user ID", null);
            }
            int userId = generatedKeys.getInt(1);

            PreparedStatement doctorStmt = conn.prepareStatement(doctorSql, PreparedStatement.RETURN_GENERATED_KEYS);
            doctorStmt.setInt(1, userId);
            doctorStmt.setInt(2, doctor.getDepartmentID());
            doctorStmt.setString(3, doctor.getSpecialization());
            doctorStmt.setString(4, doctor.getQualification());
            doctorStmt.setString(5, doctor.getAboutMe());
            doctorStmt.setDouble(6, doctor.getConsultationFee());
            doctorStmt.setDouble(7, doctor.getRating());

            int doctorRowsAffected = doctorStmt.executeUpdate();
            if (doctorRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert doctor record", null);
            }

            ResultSet generatedKeysDoctor = doctorStmt.getGeneratedKeys();
            if (!generatedKeysDoctor.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated doctor ID", null);
            }
            int doctorId = generatedKeysDoctor.getInt(1);
            doctor.setDoctorID(doctorId);
            doctor.setUserID(userId);

            conn.commit();

            return new Response<>(true, "Doctor added successfully", doctor);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error adding doctor: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public Response<Doctor> updateDoctor(Doctor doctor) {
        String userSql = "UPDATE USERS SET USERNAME = ?, FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                "PHONE_NUMBER = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String doctorSql = "UPDATE DOCTOR SET DEPARTMENT_ID = ?, SPECIALIZATION = ?, QUALIFICATION = ?, " +
                "ABOUT_ME = ?, CONSULTATION_FEE = ? WHERE USER_ID IN " +
                "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, doctor.getUsername());
            userStmt.setString(2, doctor.getFirstName());
            userStmt.setString(3, doctor.getLastName());
            userStmt.setString(4, doctor.getCnic());
            userStmt.setString(5, doctor.getEmail());
            userStmt.setString(6, doctor.getPhoneNumber());
            userStmt.setString(7, doctor.getGender());
            userStmt.setBoolean(8, doctor.isActive());
            userStmt.setString(9, doctor.getCnic()); // WHERE clause

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update user record - doctor not found", null);
            }

            // Update DOCTOR table
            PreparedStatement doctorStmt = conn.prepareStatement(doctorSql);
            doctorStmt.setInt(1, doctor.getDepartmentID());
            doctorStmt.setString(2, doctor.getSpecialization());
            doctorStmt.setString(3, doctor.getQualification());
            doctorStmt.setString(4, doctor.getAboutMe());
            doctorStmt.setDouble(5, doctor.getConsultationFee());
            doctorStmt.setString(6, doctor.getCnic()); // WHERE clause

            int doctorRowsAffected = doctorStmt.executeUpdate();
            if (doctorRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update doctor record", null);
            }

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Doctor updated successfully", doctor);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error updating doctor: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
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

}
