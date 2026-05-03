package com.pulsehms.admin.repository;

import com.pulsehms.shared.model.*;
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

    private <T> void mapUser(ResultSet rs, T user) throws Exception {
        if (user instanceof Doctor) {
            Doctor doctor = (Doctor) user;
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
        } else if (user instanceof Nurse) {
            Nurse nurse = (Nurse) user;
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
        } else if (user instanceof Staff) {
            Staff staff = (Staff) user;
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
        } else if (user instanceof Patient) {
            Patient patient = (Patient) user;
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
        }
    }

    public Response<Doctor> getDoctorByID(int doctorID){
        String sql = "SELECT u.*, d.* FROM USERS u JOIN DOCTOR d ON u.USER_ID = d.USER_ID WHERE d.DOCTOR_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, doctorID);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Doctor doctor = new Doctor();
                mapUser(rs, doctor);
                return new Response<>(true, "Doctor fetched", doctor);
            } else {
                return new Response<>(false, "Doctor not found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Error fetching doctor: " + e.getMessage(), null);
        }
    }

    public Response<VerificationRequest> getRequestByID(int requestID){
        String sql = "SELECT * FROM VERIFICATION_REQUEST WHERE REQUEST_ID = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, requestID);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                VerificationRequest request = new VerificationRequest();
                request.setRequestID(rs.getInt("REQUEST_ID"));
                request.setDoctorID(rs.getInt("DOCTOR_ID"));
                request.setOldSpecialization(rs.getString("OLD_SPECIALIZATION"));
                request.setSpecialization(rs.getString("SPECIALIZATION"));
                request.setOldQualification(rs.getString("OLD_QUALIFICATION"));
                request.setQualification(rs.getString("QUALIFICATION"));
                request.setOldConsultationFee(rs.getDouble("OLD_CONSULTATION_FEE"));
                request.setConsultationFee(rs.getDouble("CONSULTATION_FEE"));
                request.setOldAboutMe(rs.getString("OLD_ABOUT_ME"));
                request.setAboutMe(rs.getString("ABOUT_ME"));
                request.setRequestStatus(rs.getString("REQUEST_STATUS"));
                return new Response<>(true, "Request fetched", request);
            }
            else{
                return new Response<>(false, "Request not found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Error fetching request: " + e.getMessage(), null);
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
                mapUser(rs, doctor);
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
                mapUser(rs, nurse);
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
                mapUser(rs, staffMember);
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
                mapUser(rs, patient);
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
                mapUser(rs, doctor);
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
                mapUser(rs, nurse);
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
                mapUser(rs, staffMember);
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
            for (int i = 1; i <= 13; i++) {
                stmt.setString(i, searchPattern);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Patient patient = new Patient();
                mapUser(rs, patient);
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

    public Response<Doctor> updateDoctor(Doctor doctor) {
        String userSql = "UPDATE USERS SET USERNAME = ?, FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                       "PHONE_NUMBER = ?, PASSWORD_HASH = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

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
            userStmt.setString(7, doctor.getPasswordHash());
            userStmt.setString(8, doctor.getGender());
            userStmt.setBoolean(9, doctor.isActive());
            userStmt.setString(10, doctor.getCnic()); // WHERE clause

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
        String userSql = "UPDATE USERS SET USERNAME = ?, FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                       "PHONE_NUMBER = ?, PASSWORD_HASH = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String nurseSql = "UPDATE NURSE SET DEPARTMENT_ID = ?, SHIFT = ? WHERE USER_ID IN " +
                         "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, nurse.getUsername());
            userStmt.setString(2, nurse.getFirstName());
            userStmt.setString(3, nurse.getLastName());
            userStmt.setString(4, nurse.getCnic());
            userStmt.setString(5, nurse.getEmail());
            userStmt.setString(6, nurse.getPhoneNumber());
            userStmt.setString(7, nurse.getPasswordHash());
            userStmt.setString(8, nurse.getGender());
            userStmt.setBoolean(9, nurse.isActive());
            userStmt.setString(10, nurse.getCnic()); // WHERE clause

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
        String userSql = "UPDATE USERS SET USERNAME = ?, FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
                       "PHONE_NUMBER = ?, PASSWORD_HASH = ?, GENDER = ?, IS_ACTIVE = ? WHERE CNIC = ?";

        String staffSql = "UPDATE STAFF SET DEPARTMENT_ID = ?, SHIFT = ? WHERE USER_ID IN " +
                         "(SELECT USER_ID FROM USERS WHERE CNIC = ?)";

        try {
            // Start transaction
            conn.setAutoCommit(false);

            // Update USERS table
            PreparedStatement userStmt = conn.prepareStatement(userSql);
            userStmt.setString(1, staff.getUsername());
            userStmt.setString(2, staff.getFirstName());
            userStmt.setString(3, staff.getLastName());
            userStmt.setString(4, staff.getCnic());
            userStmt.setString(5, staff.getEmail());
            userStmt.setString(6, staff.getPhoneNumber());
            userStmt.setString(7, staff.getPasswordHash());
            userStmt.setString(8, staff.getGender());
            userStmt.setBoolean(9, staff.isActive());
            userStmt.setString(10, staff.getCnic()); // WHERE clause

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
        String userSql = "UPDATE USERS SET USERNAME = ?, FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, EMAIL_ADDRESS = ?, " +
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
            userStmt.setString(1, patient.getUsername());
            userStmt.setString(2, patient.getFirstName());
            userStmt.setString(3, patient.getLastName());
            userStmt.setString(4, patient.getCnic());
            userStmt.setString(5, patient.getEmail());
            userStmt.setString(6, patient.getPhoneNumber());
            userStmt.setString(7, patient.getPasswordHash());
            userStmt.setString(8, patient.getGender());
            userStmt.setBoolean(9, patient.isActive());
            userStmt.setString(10, patient.getCnic()); // WHERE clause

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

    public Response<List<VerificationRequest>> getAllRequests() {

        String sql = """
            SELECT VR.*, U.FIRST_NAME, U.LAST_NAME
            FROM VERIFICATION_REQUEST VR
            JOIN DOCTOR D ON VR.DOCTOR_ID = D.DOCTOR_ID
            JOIN USERS U ON D.USER_ID = U.USER_ID
            ORDER BY VR.SUBMITTED_DATE DESC
            """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            List<VerificationRequest> requests = new ArrayList<>();

            while (rs.next()) {
                VerificationRequest vr = new VerificationRequest(
                        rs.getInt("REQUEST_ID"),
                        rs.getInt("DOCTOR_ID"),
                        rs.getString("SPECIALIZATION"),
                        rs.getString("ABOUT_ME"),
                        rs.getString("QUALIFICATION"),
                        rs.getDouble("CONSULTATION_FEE"),
                        rs.getString("OLD_SPECIALIZATION"),
                        rs.getString("OLD_ABOUT_ME"),
                        rs.getString("OLD_QUALIFICATION"),
                        rs.getDouble("OLD_CONSULTATION_FEE"),
                        rs.getString("REQUEST_STATUS"),
                        rs.getString("REJECTION_REASON"),
                        rs.getTimestamp("SUBMITTED_DATE").toLocalDateTime(),
                        rs.getObject("REVIEWED_BY", Integer.class),
                        rs.getTimestamp("REVIEWED_DATE") != null
                                ? rs.getTimestamp("REVIEWED_DATE").toLocalDateTime() : null
                );
                vr.setDoctorName(rs.getString("FIRST_NAME") + " " + rs.getString("LAST_NAME"));
                requests.add(vr);
            }

            return new Response<>(true, "Requests fetched successfully", requests);

        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<List<VerificationRequest>> searchRequests(String query) {
        String sql = """
            SELECT VR.*, U.FIRST_NAME, U.LAST_NAME
            FROM VERIFICATION_REQUEST VR
            JOIN DOCTOR D ON VR.DOCTOR_ID = D.DOCTOR_ID
            JOIN USERS U ON D.USER_ID = U.USER_ID
            WHERE U.FIRST_NAME LIKE ? OR U.LAST_NAME LIKE ?
            ORDER BY VR.SUBMITTED_DATE DESC
            """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            String searchPattern = "%" + query + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            ResultSet rs = stmt.executeQuery();
            List<VerificationRequest> requests = new ArrayList<>();

            while (rs.next()) {
                VerificationRequest vr = new VerificationRequest(
                        rs.getInt("REQUEST_ID"),
                        rs.getInt("DOCTOR_ID"),
                        rs.getString("SPECIALIZATION"),
                        rs.getString("ABOUT_ME"),
                        rs.getString("QUALIFICATION"),
                        rs.getDouble("CONSULTATION_FEE"),
                        rs.getString("OLD_SPECIALIZATION"),
                        rs.getString("OLD_ABOUT_ME"),
                        rs.getString("OLD_QUALIFICATION"),
                        rs.getDouble("OLD_CONSULTATION_FEE"),
                        rs.getString("REQUEST_STATUS"),
                        rs.getString("REJECTION_REASON"),
                        rs.getTimestamp("SUBMITTED_DATE").toLocalDateTime(),
                        rs.getObject("REVIEWED_BY", Integer.class),
                        rs.getTimestamp("REVIEWED_DATE") != null
                                ? rs.getTimestamp("REVIEWED_DATE").toLocalDateTime() : null
                );
                vr.setDoctorName(rs.getString("FIRST_NAME") + " " + rs.getString("LAST_NAME"));
                requests.add(vr);
            }

            return new Response<>(true, "Search completed successfully", requests);

        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<Void> approveRequest(int requestID, int adminID, int doctorID) {
        String sql = "UPDATE VERIFICATION_REQUEST SET REQUEST_STATUS = 'Approved', REVIEWED_BY = ?, REVIEWED_DATE = NOW() WHERE REQUEST_ID = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, adminID);
            stmt.setInt(2, requestID);
            int rowsAffected = stmt.executeUpdate();
            if(rowsAffected > 0){
                return new Response<>(true, "Request approved successfully", null);
            }
            else{
                return new Response<>(false, "Request not found or already processed", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<Void> rejectRequest(int requestID, int adminID, String reason) {
        String sql = "UPDATE VERIFICATION_REQUEST SET REQUEST_STATUS = 'Rejected', REJECTION_REASON = ?, REVIEWED_BY = ?, REVIEWED_DATE = NOW() WHERE REQUEST_ID = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, reason);
            stmt.setInt(2, adminID);
            stmt.setInt(3, requestID);
            int rowsAffected = stmt.executeUpdate();
            if(rowsAffected > 0){
                return new Response<>(true, "Request rejected successfully", null);
            }
            else{
                return new Response<>(false, "Request not found or already processed", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
}