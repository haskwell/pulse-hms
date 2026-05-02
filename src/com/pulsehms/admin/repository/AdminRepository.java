package com.pulsehms.admin.repository;

import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.Nurse;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.model.Staff;
import com.pulsehms.shared.model.User;
import com.pulsehms.shared.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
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

    public List<User> findAll(String roleFilter) {
        List<User> users = new ArrayList<>();

        String query = (roleFilter == null || roleFilter.equalsIgnoreCase("All Roles"))
                ? "SELECT * FROM USERS ORDER BY USER_ID"
                : "SELECT * FROM USERS WHERE ROLE = ? ORDER BY USER_ID";

        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            if (roleFilter != null && !roleFilter.equalsIgnoreCase("All Roles")) {
                stmt.setString(1, roleFilter);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                users.add(mapRow(rs));
            }
        } catch (Exception e) {
            System.out.println("AdminRepository.findAll error: " + e.getMessage());
        }

        return users;
    }

    public List<User> search(String keyword, String roleFilter) {
        List<User> users = new ArrayList<>();

        boolean hasRole = roleFilter != null && !roleFilter.equalsIgnoreCase("All Roles");

        String base = "SELECT * FROM USERS WHERE "
                + "(CONCAT(FIRST_NAME,' ',LAST_NAME) LIKE ? OR CNIC LIKE ? OR CAST(USER_ID AS CHAR) LIKE ?)";
        if (hasRole) base += " AND ROLE = ?";
        base += " ORDER BY USER_ID";

        try {
            PreparedStatement stmt = conn.prepareStatement(base);
            String like = "%" + keyword + "%";
            stmt.setString(1, like);
            stmt.setString(2, like);
            stmt.setString(3, like);
            if (hasRole) stmt.setString(4, roleFilter);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                users.add(mapRow(rs));
            }
        } catch (Exception e) {
            System.out.println("AdminRepository.search error: " + e.getMessage());
        }

        return users;
    }

    public User findById(int userId) {
        String query = "SELECT * FROM USERS WHERE USER_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (Exception e) {
            System.out.println("AdminRepository.findById error: " + e.getMessage());
        }
        return null;
    }

    public int save(User user) {
        String query = "INSERT INTO USERS "
                + "(USERNAME, FIRST_NAME, LAST_NAME, CNIC, EMAIL_ADDRESS, PHONE_NUMBER, "
                + " PASSWORD_HASH, GENDER, ROLE, IS_ACTIVE) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 1)";
        try {
            PreparedStatement stmt = conn.prepareStatement(query,
                    PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getFirstName());
            stmt.setString(3, user.getLastName());
            stmt.setString(4, user.getCnic());
            stmt.setString(5, user.getEmail());
            stmt.setString(6, user.getPhoneNumber());
            stmt.setString(7, user.getPasswordHash());
            stmt.setString(8, user.getGender());
            stmt.setString(9, user.getRole());

            int affected = stmt.executeUpdate();
            if (affected > 0) {
                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) return keys.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("AdminRepository.save error: " + e.getMessage());
        }
        return -1;
    }

    public boolean insertRoleRow(int userId, String role) {
        try {
            switch (role) {
                case "Doctor" -> {
                    String q = "INSERT INTO DOCTOR "
                            + "(USER_ID, DEPARTMENT_ID, SPECIALIZATION, QUALIFICATION, CONSULTATION_FEE) "
                            + "VALUES (?, 1, 'General', 'MBBS', 0.00)";
                    PreparedStatement stmt = conn.prepareStatement(q);
                    stmt.setInt(1, userId);
                    stmt.executeUpdate();
                }
                case "Nurse" -> {
                    String q = "INSERT INTO NURSE (USER_ID, DEPARTMENT_ID, SHIFT) VALUES (?, 1, 'Morning')";
                    PreparedStatement stmt = conn.prepareStatement(q);
                    stmt.setInt(1, userId);
                    stmt.executeUpdate();
                }
                case "Staff" -> {
                    String q = "INSERT INTO STAFF (USER_ID, DEPARTMENT_ID, SHIFT) VALUES (?, 1, 'Morning')";
                    PreparedStatement stmt = conn.prepareStatement(q);
                    stmt.setInt(1, userId);
                    stmt.executeUpdate();
                }
                case "Patient" -> {
                    String q = "INSERT INTO PATIENT "
                            + "(USER_ID, DOB, EMERGENCY_NAME, EMERGENCY_PHONE) "
                            + "VALUES (?, '2000-01-01', 'Emergency Contact', '0300-0000000')";
                    PreparedStatement stmt = conn.prepareStatement(q);
                    stmt.setInt(1, userId);
                    stmt.executeUpdate();
                }

            }
            return true;
        } catch (Exception e) {
            System.out.println("AdminRepository.insertRoleRow error: " + e.getMessage());
            return false;
        }
    }

    public boolean update(User user) {
        String query = "UPDATE USERS SET "
                + "FIRST_NAME = ?, LAST_NAME = ?, CNIC = ?, "
                + "EMAIL_ADDRESS = ?, PHONE_NUMBER = ?, GENDER = ?, IS_ACTIVE = ? "
                + "WHERE USER_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, user.getFirstName());
            stmt.setString(2, user.getLastName());
            stmt.setString(3, user.getCnic());
            stmt.setString(4, user.getEmail());
            stmt.setString(5, user.getPhoneNumber());
            stmt.setString(6, user.getGender());
            stmt.setInt   (7, user.isActive() ? 1 : 0);
            stmt.setInt   (8, user.getUserID());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("AdminRepository.update error: " + e.getMessage());
            return false;
        }
    }

    public boolean updateRoleSpecific(User user) {
        try {
            if (user instanceof Doctor d) {
                String q = "UPDATE DOCTOR SET "
                        + "DEPARTMENT_ID = ?, SPECIALIZATION = ?, QUALIFICATION = ?, "
                        + "ABOUT_ME = ?, CONSULTATION_FEE = ? "
                        + "WHERE USER_ID = ?";
                PreparedStatement stmt = conn.prepareStatement(q);
                stmt.setInt   (1, d.getDepartmentID());
                stmt.setString(2, d.getSpecialization());
                stmt.setString(3, d.getQualification());
                stmt.setString(4, d.getAboutMe());
                stmt.setDouble(5, d.getConsultationFee());
                stmt.setInt   (6, d.getUserID());
                return stmt.executeUpdate() > 0;

            } else if (user instanceof Nurse n) {
                String q = "UPDATE NURSE SET DEPARTMENT_ID = ?, SHIFT = ? WHERE USER_ID = ?";
                PreparedStatement stmt = conn.prepareStatement(q);
                stmt.setInt   (1, n.getDepartmentID());
                stmt.setString(2, n.getShift());
                stmt.setInt   (3, n.getUserID());
                return stmt.executeUpdate() > 0;

            } else if (user instanceof Staff s) {
                String q = "UPDATE STAFF SET DEPARTMENT_ID = ?, SHIFT = ? WHERE USER_ID = ?";
                PreparedStatement stmt = conn.prepareStatement(q);
                stmt.setInt   (1, s.getDepartmentID());
                stmt.setString(2, s.getShift());
                stmt.setInt   (3, s.getUserID());
                return stmt.executeUpdate() > 0;

            } else if (user instanceof Patient p) {
                String q = "UPDATE PATIENT SET "
                        + "DOB = ?, BLOOD_GROUP = ?, ADDRESS = ?, CITY = ?, "
                        + "EMERGENCY_NAME = ?, EMERGENCY_PHONE = ?, "
                        + "HEIGHT_CM = ?, WEIGHT_KG = ?, "
                        + "ALLERGIES = ?, DISEASES = ?, MEDICATIONS = ? "
                        + "WHERE USER_ID = ?";
                PreparedStatement stmt = conn.prepareStatement(q);
                stmt.setDate  (1,  p.getDob() != null ? Date.valueOf(p.getDob()) : null);
                stmt.setString(2,  p.getBloodGroup());
                stmt.setString(3,  p.getAddress());
                stmt.setString(4,  p.getCity());
                stmt.setString(5,  p.getEmergencyName());
                stmt.setString(6,  p.getEmergencyPhone());
                stmt.setDouble(7,  p.getHeightCm());
                stmt.setDouble(8,  p.getWeightKg());
                stmt.setString(9,  p.getAllergies());
                stmt.setString(10, p.getDiseases());
                stmt.setString(11, p.getMedications());
                stmt.setInt   (12, p.getUserID());
                return stmt.executeUpdate() > 0;

            } else {

                return true;
            }
        } catch (Exception e) {
            System.out.println("AdminRepository.updateRoleSpecific error: " + e.getMessage());
            return false;
        }
    }

    public boolean updateStatus(int userId, boolean active) {
        String query = "UPDATE USERS SET IS_ACTIVE = ? WHERE USER_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, active ? 0 : 1);
            stmt.setInt(2, userId);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("AdminRepository.updateStatus error: " + e.getMessage());
            return false;
        }
    }

    public boolean existsByCnic(String cnic) {
        return existsByField("CNIC", cnic);
    }

    public boolean existsByUsername(String username) {
        return existsByField("USERNAME", username);
    }

    public boolean existsByCnicForOtherUser(String cnic, int excludeUserId) {
        String query = "SELECT 1 FROM USERS WHERE CNIC = ? AND USER_ID <> ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, cnic);
            stmt.setInt   (2, excludeUserId);
            return stmt.executeQuery().next();
        } catch (Exception e) {
            System.out.println("AdminRepository.existsByCnicForOtherUser error: " + e.getMessage());
            return false;
        }
    }

    private boolean existsByField(String column, String value) {
        String query = "SELECT 1 FROM USERS WHERE " + column + " = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, value);
            return stmt.executeQuery().next();
        } catch (Exception e) {
            System.out.println("AdminRepository.existsByField error: " + e.getMessage());
            return false;
        }
    }

    private User mapRow(ResultSet rs) throws Exception {
        int    userID       = rs.getInt("USER_ID");
        String username     = rs.getString("USERNAME");
        String firstName    = rs.getString("FIRST_NAME");
        String lastName     = rs.getString("LAST_NAME");
        String cnic         = rs.getString("CNIC");
        String email        = rs.getString("EMAIL_ADDRESS");
        String phoneNumber  = rs.getString("PHONE_NUMBER");
        String passwordHash = rs.getString("PASSWORD_HASH");
        String gender       = rs.getString("GENDER");
        String role         = rs.getString("ROLE");
        boolean isActive    = rs.getBoolean("IS_ACTIVE");
        LocalDateTime createdDate = rs.getTimestamp("CREATED_DATE").toLocalDateTime();

        User res = switch (role) {
            case "Doctor"  -> loadDoctorData (userID, username, firstName, lastName,
                    cnic, email, phoneNumber, passwordHash, gender, role, isActive);
            case "Nurse"   -> loadNurseData  (userID, username, firstName, lastName,
                    cnic, email, phoneNumber, passwordHash, gender, role, isActive);
            case "Staff"   -> loadStaffData  (userID, username, firstName, lastName,
                    cnic, email, phoneNumber, passwordHash, gender, role, isActive);
            case "Patient" -> loadPatientData(userID, username, firstName, lastName,
                    cnic, email, phoneNumber, passwordHash, gender, role, isActive);
            default        -> {
                User user = new User();
                user.setUserID(userID);       user.setUsername(username);
                user.setFirstName(firstName); user.setLastName(lastName);
                user.setCnic(cnic);           user.setEmail(email);
                user.setPhoneNumber(phoneNumber);
                user.setPasswordHash(passwordHash);
                user.setGender(gender);       user.setRole(role);
                user.setActive(isActive);
                yield user;
            }
        };
        res.setDateCreated(createdDate);
        return res;
    }

    private Doctor loadDoctorData(int userID, String username, String firstName, String lastName,
                                  String cnic, String email, String phoneNumber, String passwordHash,
                                  String gender, String role, boolean isActive) throws Exception {
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM DOCTOR WHERE USER_ID = ?");
        stmt.setInt(1, userID);
        ResultSet rs = stmt.executeQuery();

        Doctor d = new Doctor();
        d.setUserID(userID);           d.setUsername(username);
        d.setFirstName(firstName);     d.setLastName(lastName);
        d.setCnic(cnic);               d.setEmail(email);
        d.setPhoneNumber(phoneNumber); d.setPasswordHash(passwordHash);
        d.setGender(gender);           d.setRole(role);
        d.setActive(isActive);

        if (rs.next()) {
            d.setDoctorID       (rs.getInt("DOCTOR_ID"));
            d.setDepartmentID   (rs.getInt("DEPARTMENT_ID"));
            d.setSpecialization (rs.getString("SPECIALIZATION"));
            d.setQualification  (rs.getString("QUALIFICATION"));
            d.setAboutMe        (rs.getString("ABOUT_ME"));
            d.setConsultationFee(rs.getDouble("CONSULTATION_FEE"));
            d.setRating         (rs.getDouble("RATING"));
        }
        return d;
    }

    private Nurse loadNurseData(int userID, String username, String firstName, String lastName,
                                String cnic, String email, String phoneNumber, String passwordHash,
                                String gender, String role, boolean isActive) throws Exception {
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM NURSE WHERE USER_ID = ?");
        stmt.setInt(1, userID);
        ResultSet rs = stmt.executeQuery();

        Nurse n = new Nurse();
        n.setUserID(userID);           n.setUsername(username);
        n.setFirstName(firstName);     n.setLastName(lastName);
        n.setCnic(cnic);               n.setEmail(email);
        n.setPhoneNumber(phoneNumber); n.setPasswordHash(passwordHash);
        n.setGender(gender);           n.setRole(role);
        n.setActive(isActive);

        if (rs.next()) {
            n.setNurseID     (rs.getInt("NURSE_ID"));
            n.setDepartmentID(rs.getInt("DEPARTMENT_ID"));
            n.setShift       (rs.getString("SHIFT"));
        }
        return n;
    }

    private Staff loadStaffData(int userID, String username, String firstName, String lastName,
                                String cnic, String email, String phoneNumber, String passwordHash,
                                String gender, String role, boolean isActive) throws Exception {
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM STAFF WHERE USER_ID = ?");
        stmt.setInt(1, userID);
        ResultSet rs = stmt.executeQuery();

        Staff s = new Staff();
        s.setUserID(userID);           s.setUsername(username);
        s.setFirstName(firstName);     s.setLastName(lastName);
        s.setCnic(cnic);               s.setEmail(email);
        s.setPhoneNumber(phoneNumber); s.setPasswordHash(passwordHash);
        s.setGender(gender);           s.setRole(role);
        s.setActive(isActive);

        if (rs.next()) {
            s.setStaffID     (rs.getInt("STAFF_ID"));
            s.setDepartmentID(rs.getInt("DEPARTMENT_ID"));
            s.setShift       (rs.getString("SHIFT"));
        }
        return s;
    }

    private Patient loadPatientData(int userID, String username, String firstName, String lastName,
                                    String cnic, String email, String phoneNumber, String passwordHash,
                                    String gender, String role, boolean isActive) throws Exception {
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM PATIENT WHERE USER_ID = ?");
        stmt.setInt(1, userID);
        ResultSet rs = stmt.executeQuery();

        Patient p = new Patient();
        p.setUserID(userID);           p.setUsername(username);
        p.setFirstName(firstName);     p.setLastName(lastName);
        p.setCnic(cnic);               p.setEmail(email);
        p.setPhoneNumber(phoneNumber); p.setPasswordHash(passwordHash);
        p.setGender(gender);           p.setRole(role);
        p.setActive(isActive);

        if (rs.next()) {
            p.setPatientID   (rs.getInt("PATIENT_ID"));
            Date sqlDate = rs.getDate("DOB");
            if (sqlDate != null) p.setDob(sqlDate.toLocalDate());
            p.setBloodGroup  (rs.getString("BLOOD_GROUP"));
            p.setAddress     (rs.getString("ADDRESS"));
            p.setCity        (rs.getString("CITY"));
            p.setEmergencyName (rs.getString("EMERGENCY_NAME"));
            p.setEmergencyPhone(rs.getString("EMERGENCY_PHONE"));
            p.setHeightCm    (rs.getDouble("HEIGHT_CM"));
            p.setWeightKg    (rs.getDouble("WEIGHT_KG"));
            p.setAllergies   (rs.getString("ALLERGIES"));
            p.setDiseases    (rs.getString("DISEASES"));
            p.setMedications (rs.getString("MEDICATIONS"));
        }
        return p;
    }
}