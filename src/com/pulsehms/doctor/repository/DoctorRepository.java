package com.pulsehms.doctor.repository;

import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.util.DBConnection;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DoctorRepository {

    private final Connection conn;

    public DoctorRepository() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection failed", e);
        }
    }

    public Response<Void> sendVerificationRequest(Doctor updatedDoctor, Doctor currentDoctor) {

        String sql = """
            INSERT INTO VERIFICATION_REQUEST(DOCTOR_ID, SPECIALIZATION, ABOUT_ME, QUALIFICATION, CONSULTATION_FEE,
                                             OLD_SPECIALIZATION, OLD_ABOUT_ME, OLD_QUALIFICATION, OLD_CONSULTATION_FEE)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, updatedDoctor.getDoctorID());
            stmt.setString(2, updatedDoctor.getSpecialization());
            stmt.setString(3, updatedDoctor.getAboutMe());
            stmt.setString(4, updatedDoctor.getQualification());
            stmt.setDouble(5, updatedDoctor.getConsultationFee());
            stmt.setString(6, currentDoctor.getSpecialization());
            stmt.setString(7, currentDoctor.getAboutMe());
            stmt.setString(8, currentDoctor.getQualification());
            stmt.setDouble(9, currentDoctor.getConsultationFee());

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                return new Response<>(true, "Verification request sent successfully", null);
            } else {
                return new Response<>(false, "Failed to send verification request", null);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

}
