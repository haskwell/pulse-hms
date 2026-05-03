package com.pulsehms.admin.repository;

import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.Nurse;
import com.pulsehms.shared.model.Staff;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.util.DBConnection;
import com.pulsehms.shared.util.Response;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    private final Connection conn;

    public AdminRepository() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }

    public Response<List<Doctor>> getAllDoctors() {
        String query = "SELECT u.*, d.* FROM USERS u JOIN DOCTOR d ON u.USER_ID = d.USER_ID";
        List<Doctor> doctors = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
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
                doctors.add(doctor);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Doctors fetched", doctors);
    }

    public Response<List<Nurse>> getAllNurses() {
        String query = "SELECT u.*, n.* FROM USERS u JOIN NURSE n ON u.USER_ID = n.USER_ID";
        List<Nurse> nurses = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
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
                nurses.add(nurse);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Nurses fetched", nurses);
    }

    public Response<List<Staff>> getAllStaff() {
        String query = "SELECT u.*, s.* FROM USERS u JOIN STAFF s ON u.USER_ID = s.USER_ID";
        List<Staff> staff = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Staff staffMember = new Staff();
                staffMember.setUserID(rs.getInt("USER_ID"));
                staffMember.setUsername(rs.getString("USERNAME"));
                staffMember.setFirstName(rs.getString("FIRST_NAME"));
                staffMember.setLastName(rs.getString("LAST_NAME"));
                staffMember.setCnic(rs.getString("CNIC"));
                staffMember.setEmail(rs.getString("EMAIL_ADDRESS"));
                staffMember.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                staffMember.setPasswordHash(rs.getString("PASSWORD_HASH"));
                staffMember.setGender(rs.getString("GENDER"));
                staffMember.setRole(rs.getString("ROLE"));
                staffMember.setActive(rs.getBoolean("IS_ACTIVE"));
                staffMember.setDateCreated(rs.getTimestamp("CREATED_DATE").toLocalDateTime());
                staffMember.setStaffID(rs.getInt("STAFF_ID"));
                staffMember.setDepartmentID(rs.getInt("DEPARTMENT_ID"));
                staffMember.setShift(rs.getString("SHIFT"));
                staff.add(staffMember);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Staff fetched", staff);
    }

    public Response<List<Patient>> getAllPatients() {
        String query = "SELECT u.*, p.* FROM USERS u JOIN PATIENT p ON u.USER_ID = p.USER_ID";
        List<Patient> patients = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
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
                patients.add(patient);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Patients fetched", patients);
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
                doctors.add(doctor);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Doctors searched", doctors);
    }

    public Response<List<Nurse>> searchNurses(String query) {
        String sql = "SELECT u.*, n.* FROM USERS u JOIN NURSE n ON u.USER_ID = n.USER_ID " +
                     "WHERE u.USERNAME LIKE ? OR u.FIRST_NAME LIKE ? OR u.LAST_NAME LIKE ? OR " +
                     "u.CNIC LIKE ? OR u.EMAIL_ADDRESS LIKE ? OR u.PHONE_NUMBER LIKE ? OR " +
                     "n.SHIFT LIKE ?";
        List<Nurse> nurses = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            String searchPattern = "%" + query + "%";
            for (int i = 1; i <= 7; i++) {
                stmt.setString(i, searchPattern);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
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
                nurses.add(nurse);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Nurses searched", nurses);
    }

    public Response<List<Staff>> searchStaff(String query) {
        String sql = "SELECT u.*, s.* FROM USERS u JOIN STAFF s ON u.USER_ID = s.USER_ID " +
                     "WHERE u.USERNAME LIKE ? OR u.FIRST_NAME LIKE ? OR u.LAST_NAME LIKE ? OR " +
                     "u.CNIC LIKE ? OR u.EMAIL_ADDRESS LIKE ? OR u.PHONE_NUMBER LIKE ? OR " +
                     "s.SHIFT LIKE ?";
        List<Staff> staff = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            String searchPattern = "%" + query + "%";
            for (int i = 1; i <= 7; i++) {
                stmt.setString(i, searchPattern);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Staff staffMember = new Staff();
                staffMember.setUserID(rs.getInt("USER_ID"));
                staffMember.setUsername(rs.getString("USERNAME"));
                staffMember.setFirstName(rs.getString("FIRST_NAME"));
                staffMember.setLastName(rs.getString("LAST_NAME"));
                staffMember.setCnic(rs.getString("CNIC"));
                staffMember.setEmail(rs.getString("EMAIL_ADDRESS"));
                staffMember.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                staffMember.setPasswordHash(rs.getString("PASSWORD_HASH"));
                staffMember.setGender(rs.getString("GENDER"));
                staffMember.setRole(rs.getString("ROLE"));
                staffMember.setActive(rs.getBoolean("IS_ACTIVE"));
                staffMember.setDateCreated(rs.getTimestamp("CREATED_DATE").toLocalDateTime());
                staffMember.setStaffID(rs.getInt("STAFF_ID"));
                staffMember.setDepartmentID(rs.getInt("DEPARTMENT_ID"));
                staffMember.setShift(rs.getString("SHIFT"));
                staff.add(staffMember);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Staff searched", staff);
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
                patients.add(patient);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Response<>(true, "Patients searched", patients);
    }

    public Response<Doctor> addDoctor(Doctor doctor) {
        String userSql = "INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, " +
                        "PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE, CREATED_DATE) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        String doctorSql = "INSERT INTO DOCTOR (USER_ID, DEPARTMENT_ID, SPECIALIZATION, QUALIFICATION, " +
                          "ABOUT_ME, CONSULTATION_FEE, RATING) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Insert into USERS table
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

            // Get generated USER_ID
            ResultSet generatedKeys = userStmt.getGeneratedKeys();
            if (!generatedKeys.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated user ID", null);
            }
            int userId = generatedKeys.getInt(1);

            // Insert into DOCTOR table
            PreparedStatement doctorStmt = conn.prepareStatement(doctorSql);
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

            // Set the generated IDs in the doctor object
            doctor.setUserID(userId);
            doctor.setDoctorID(userId); // Assuming DOCTOR_ID is same as USER_ID for simplicity

            // Commit transaction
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

    public Response<Nurse> addNurse(Nurse nurse) {
        String userSql = "INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, " +
                        "PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE, CREATED_DATE) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        String nurseSql = "INSERT INTO NURSE (USER_ID, DEPARTMENT_ID, SHIFT) VALUES (?, ?, ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Insert into USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql, PreparedStatement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, nurse.getUsername());
            userStmt.setString(2, nurse.getFirstName());
            userStmt.setString(3, nurse.getLastName());
            userStmt.setString(4, nurse.getCnic());
            userStmt.setString(5, nurse.getEmail());
            userStmt.setString(6, nurse.getPhoneNumber());
            userStmt.setString(7, nurse.getPasswordHash());
            userStmt.setString(8, nurse.getGender());
            userStmt.setString(9, nurse.getRole());
            userStmt.setBoolean(10, nurse.isActive());

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert user record", null);
            }

            // Get generated USER_ID
            ResultSet generatedKeys = userStmt.getGeneratedKeys();
            if (!generatedKeys.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated user ID", null);
            }
            int userId = generatedKeys.getInt(1);

            // Insert into NURSE table
            PreparedStatement nurseStmt = conn.prepareStatement(nurseSql);
            nurseStmt.setInt(1, userId);
            nurseStmt.setInt(2, nurse.getDepartmentID());
            nurseStmt.setString(3, nurse.getShift());

            int nurseRowsAffected = nurseStmt.executeUpdate();
            if (nurseRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert nurse record", null);
            }

            // Set the generated IDs in the nurse object
            nurse.setUserID(userId);
            nurse.setNurseID(userId); // Assuming NURSE_ID is same as USER_ID for simplicity

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Nurse added successfully", nurse);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error adding nurse: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Response<Staff> addStaff(Staff staff) {
        String userSql = "INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, " +
                        "PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE, CREATED_DATE) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        String staffSql = "INSERT INTO STAFF (USER_ID, DEPARTMENT_ID, SHIFT) VALUES (?, ?, ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Insert into USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql, PreparedStatement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, staff.getUsername());
            userStmt.setString(2, staff.getFirstName());
            userStmt.setString(3, staff.getLastName());
            userStmt.setString(4, staff.getCnic());
            userStmt.setString(5, staff.getEmail());
            userStmt.setString(6, staff.getPhoneNumber());
            userStmt.setString(7, staff.getPasswordHash());
            userStmt.setString(8, staff.getGender());
            userStmt.setString(9, staff.getRole());
            userStmt.setBoolean(10, staff.isActive());

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert user record", null);
            }

            // Get generated USER_ID
            ResultSet generatedKeys = userStmt.getGeneratedKeys();
            if (!generatedKeys.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated user ID", null);
            }
            int userId = generatedKeys.getInt(1);

            // Insert into STAFF table
            PreparedStatement staffStmt = conn.prepareStatement(staffSql);
            staffStmt.setInt(1, userId);
            staffStmt.setInt(2, staff.getDepartmentID());
            staffStmt.setString(3, staff.getShift());

            int staffRowsAffected = staffStmt.executeUpdate();
            if (staffRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert staff record", null);
            }

            // Set the generated IDs in the staff object
            staff.setUserID(userId);
            staff.setStaffID(userId); // Assuming STAFF_ID is same as USER_ID for simplicity

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Staff added successfully", staff);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error adding staff: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Response<Patient> addPatient(Patient patient) {
        String userSql = "INSERT INTO USERS (USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, " +
                        "PHONE_NUMBER, PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE, CREATED_DATE) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        String patientSql = "INSERT INTO PATIENT (USER_ID, DOB, BLOOD_GROUP, ADDRESS, CITY, " +
                           "EMERGENCY_NAME, EMERGENCY_PHONE, HEIGHT_CM, WEIGHT_KG, ALLERGIES, " +
                           "DISEASES, MEDICATIONS) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Insert into USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql, PreparedStatement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, patient.getUsername());
            userStmt.setString(2, patient.getFirstName());
            userStmt.setString(3, patient.getLastName());
            userStmt.setString(4, patient.getCnic());
            userStmt.setString(5, patient.getEmail());
            userStmt.setString(6, patient.getPhoneNumber());
            userStmt.setString(7, patient.getPasswordHash());
            userStmt.setString(8, patient.getGender());
            userStmt.setString(9, patient.getRole());
            userStmt.setBoolean(10, patient.isActive());

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert user record", null);
            }

            // Get generated USER_ID
            ResultSet generatedKeys = userStmt.getGeneratedKeys();
            if (!generatedKeys.next()) {
                conn.rollback();
                return new Response<>(false, "Failed to get generated user ID", null);
            }
            int userId = generatedKeys.getInt(1);

            // Insert into PATIENT table
            PreparedStatement patientStmt = conn.prepareStatement(patientSql);
            patientStmt.setInt(1, userId);
            patientStmt.setDate(2, java.sql.Date.valueOf(patient.getDob()));
            patientStmt.setString(3, patient.getBloodGroup());
            patientStmt.setString(4, patient.getAddress());
            patientStmt.setString(5, patient.getCity());
            patientStmt.setString(6, patient.getEmergencyName());
            patientStmt.setString(7, patient.getEmergencyPhone());
            patientStmt.setDouble(8, patient.getHeightCm());
            patientStmt.setDouble(9, patient.getWeightKg());
            patientStmt.setString(10, patient.getAllergies());
            patientStmt.setString(11, patient.getDiseases());
            patientStmt.setString(12, patient.getMedications());

            int patientRowsAffected = patientStmt.executeUpdate();
            if (patientRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to insert patient record", null);
            }

            // Set the generated IDs in the patient object
            patient.setUserID(userId);
            patient.setPatientID(userId); // Assuming PATIENT_ID is same as USER_ID for simplicity

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Patient added successfully", patient);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error adding patient: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Update methods with proper SQL statements
    public Response<Doctor> updateDoctor(Doctor doctor) {
        String userSql = "UPDATE USERS SET FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                       "PHONE_NUMBER = ?, PASSWORD_HASH = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String doctorSql = "UPDATE DOCTOR SET DEPARTMENT_ID = ?, SPECIALIZATION = ?, QUALIFICATION = ?, " +
                          "ABOUT_ME = ?, CONSULTATION_FEE = ? WHERE USER_ID IN " +
                          "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, doctor.getFirstName());
            userStmt.setString(2, doctor.getLastName());
            userStmt.setString(3, doctor.getCnic());
            userStmt.setString(4, doctor.getEmail());
            userStmt.setString(5, doctor.getPhoneNumber());
            userStmt.setString(6, doctor.getPasswordHash());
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

    public Response<Nurse> updateNurse(Nurse nurse) {
        String userSql = "UPDATE USERS SET FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                       "PHONE_NUMBER = ?, PASSWORD_HASH = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String nurseSql = "UPDATE NURSE SET DEPARTMENT_ID = ?, SHIFT = ? WHERE USER_ID IN " +
                         "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, nurse.getFirstName());
            userStmt.setString(2, nurse.getLastName());
            userStmt.setString(3, nurse.getCnic());
            userStmt.setString(4, nurse.getEmail());
            userStmt.setString(5, nurse.getPhoneNumber());
            userStmt.setString(6, nurse.getPasswordHash());
            userStmt.setString(7, nurse.getGender());
            userStmt.setBoolean(8, nurse.isActive());
            userStmt.setString(9, nurse.getCnic()); // WHERE clause

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update user record - nurse not found", null);
            }

            // Update NURSE table
            PreparedStatement nurseStmt = conn.prepareStatement(nurseSql);
            nurseStmt.setInt(1, nurse.getDepartmentID());
            nurseStmt.setString(2, nurse.getShift());
            nurseStmt.setString(3, nurse.getCnic()); // WHERE clause

            int nurseRowsAffected = nurseStmt.executeUpdate();
            if (nurseRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update nurse record", null);
            }

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Nurse updated successfully", nurse);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error updating nurse: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Response<Staff> updateStaff(Staff staff) {
        String userSql = "UPDATE USERS SET FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                       "PHONE_NUMBER = ?, PASSWORD_HASH = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String staffSql = "UPDATE STAFF SET DEPARTMENT_ID = ?, SHIFT = ? WHERE USER_ID IN " +
                         "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, staff.getFirstName());
            userStmt.setString(2, staff.getLastName());
            userStmt.setString(3, staff.getCnic());
            userStmt.setString(4, staff.getEmail());
            userStmt.setString(5, staff.getPhoneNumber());
            userStmt.setString(6, staff.getPasswordHash());
            userStmt.setString(7, staff.getGender());
            userStmt.setBoolean(8, staff.isActive());
            userStmt.setString(9, staff.getCnic()); // WHERE clause

            int userRowsAffected = userStmt.executeUpdate();
            if (userRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update user record - staff not found", null);
            }

            // Update STAFF table
            PreparedStatement staffStmt = conn.prepareStatement(staffSql);
            staffStmt.setInt(1, staff.getDepartmentID());
            staffStmt.setString(2, staff.getShift());
            staffStmt.setString(3, staff.getCnic()); // WHERE clause

            int staffRowsAffected = staffStmt.executeUpdate();
            if (staffRowsAffected == 0) {
                conn.rollback();
                return new Response<>(false, "Failed to update staff record", null);
            }

            // Commit transaction
            conn.commit();

            return new Response<>(true, "Staff updated successfully", staff);

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            return new Response<>(false, "Error updating staff: " + e.getMessage(), null);
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Response<Patient> updatePatient(Patient patient) {
        String userSql = "UPDATE USERS SET FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                       "PHONE_NUMBER = ?, PASSWORD_HASH = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String patientSql = "UPDATE PATIENT SET DOB = ?, BLOOD_GROUP = ?, ADDRESS = ?, CITY = ?, " +
                          "EMERGENCY_NAME = ?, EMERGENCY_PHONE = ?, HEIGHT_CM = ?, WEIGHT_KG = ?, " +
                          "ALLERGIES = ?, DISEASES = ?, MEDICATIONS = ? WHERE USER_ID IN " +
                          "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, patient.getFirstName());
            userStmt.setString(2, patient.getLastName());
            userStmt.setString(3, patient.getCnic());
            userStmt.setString(4, patient.getEmail());
            userStmt.setString(5, patient.getPhoneNumber());
            userStmt.setString(6, patient.getPasswordHash());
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

            return new Response<>(true, "Patient updated successfully", patient);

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

    // Dashboard statistics methods
    public Response<List<Integer>> getUserCount() {
        String query = "SELECT " +
                      "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Admin') as admin_count, " +
                      "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Doctor') as doctor_count, " +
                      "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Nurse') as nurse_count, " +
                      "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Staff') as staff_count, " +
                      "(SELECT COUNT(*) FROM USERS WHERE ROLE = 'Patient') as patient_count, " +
                      "(SELECT COUNT(*) FROM USERS) as total_count";
        
        List<Integer> counts = new ArrayList<>();
        
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                counts.add(rs.getInt("admin_count"));
                counts.add(rs.getInt("doctor_count"));
                counts.add(rs.getInt("nurse_count"));
                counts.add(rs.getInt("staff_count"));
                counts.add(rs.getInt("patient_count"));
                counts.add(rs.getInt("total_count"));
            }
            
            return new Response<>(true, "User counts retrieved successfully", counts);
            
        } catch (Exception e) {
            return new Response<>(false, "Error retrieving user counts: " + e.getMessage(), null);
        }
    }
}