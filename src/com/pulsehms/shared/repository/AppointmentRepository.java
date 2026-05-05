package com.pulsehms.shared.repository;

import com.pulsehms.shared.model.Appointment;
import com.pulsehms.shared.model.DoctorSlot;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AppointmentRepository extends BaseRepository{

    public AppointmentRepository() {
        super();
    }

    public Response<Void> bookAppointment(int doctorID, int slotID) {
        int userID = Session.getCurrentUser().getUserID();
        String getPatientID = "SELECT PATIENT_ID FROM PATIENT WHERE USER_ID = ?";
        String insertAppointment = """
        INSERT INTO APPOINTMENT (SLOT_ID, DOCTOR_ID, PATIENT_ID, BOOKED_BY)
        VALUES (?, ?, ?, ?)
        """;
        String markSlotBooked = "UPDATE DOCTOR_SLOTS SET IS_BOOKED = 1 WHERE SLOT_ID = ?";
        try {
            conn.setAutoCommit(false);
            PreparedStatement ps = conn.prepareStatement(getPatientID);
            ps.setInt(1, userID);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) { conn.rollback(); return new Response<>(false, "Patient not found.", null); }
            int patientID = rs.getInt("PATIENT_ID");

            PreparedStatement apptStmt = conn.prepareStatement(insertAppointment);
            apptStmt.setInt(1, slotID);
            apptStmt.setInt(2, doctorID);
            apptStmt.setInt(3, patientID);
            apptStmt.setInt(4, userID);
            apptStmt.executeUpdate();

            PreparedStatement slotStmt = conn.prepareStatement(markSlotBooked);
            slotStmt.setInt(1, slotID);
            slotStmt.executeUpdate();

            conn.commit();
            return new Response<>(true, "Appointment booked successfully.", null);
        } catch (Exception e) {
            e.printStackTrace();
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }
    public Response<Void> bookAppointment(int doctorID, int slotID, int patientID, int bookedByUserID) {
        String insertAppointment = """
        INSERT INTO APPOINTMENT (SLOT_ID, DOCTOR_ID, PATIENT_ID, BOOKED_BY)
        VALUES (?, ?, ?, ?)
        """;
        String markSlotBooked = "UPDATE DOCTOR_SLOTS SET IS_BOOKED = 1 WHERE SLOT_ID = ?";
        try {
            conn.setAutoCommit(false);

            PreparedStatement apptStmt = conn.prepareStatement(insertAppointment);
            apptStmt.setInt(1, slotID);
            apptStmt.setInt(2, doctorID);
            apptStmt.setInt(3, patientID);
            apptStmt.setInt(4, bookedByUserID);
            apptStmt.executeUpdate();

            PreparedStatement slotStmt = conn.prepareStatement(markSlotBooked);
            slotStmt.setInt(1, slotID);
            slotStmt.executeUpdate();

            conn.commit();
            return new Response<>(true, "Appointment booked successfully.", null);
        } catch (Exception e) {
            e.printStackTrace();
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }
    public Response<Void> cancelAppointment(int appointmentID) {
        String updateAppointment = "UPDATE APPOINTMENT SET STATUS = 'Cancelled' WHERE APPOINTMENT_ID = ?";
        String freeSlot = """
        UPDATE DOCTOR_SLOTS SET IS_BOOKED = 0
        WHERE SLOT_ID = (SELECT SLOT_ID FROM APPOINTMENT WHERE APPOINTMENT_ID = ?)
        """;
        try {
            conn.setAutoCommit(false);
            PreparedStatement freeStmt = conn.prepareStatement(freeSlot);
            freeStmt.setInt(1, appointmentID);
            freeStmt.executeUpdate();

            PreparedStatement cancelStmt = conn.prepareStatement(updateAppointment);
            cancelStmt.setInt(1, appointmentID);
            cancelStmt.executeUpdate();

            conn.commit();
            return new Response<>(true, "Appointment cancelled.", null);
        } catch (Exception e) {
            e.printStackTrace();
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }
    public Response<List<Appointment>> getMyAppointments() {
        int userID = Session.getCurrentUser().getUserID();
        List<Appointment> appointments = new ArrayList<>();
        String query = """
            SELECT A.APPOINTMENT_ID, A.SLOT_ID, A.DOCTOR_ID, A.STATUS,
                   CONCAT(U.FIRST_NAME, ' ', U.LAST_NAME) AS DOCTOR_NAME,
                   D.SPECIALIZATION AS SPECIALITY,
                   DATE_FORMAT(DS.DATE, '%Y-%m-%d') AS DATE,
                   DATE_FORMAT(DS.START_TIME, '%H:%i:%s') AS TIME
            FROM APPOINTMENT A
            JOIN DOCTOR D ON A.DOCTOR_ID = D.DOCTOR_ID
            JOIN USERS U ON D.USER_ID = U.USER_ID
            JOIN DOCTOR_SLOTS DS ON A.SLOT_ID = DS.SLOT_ID
            WHERE A.PATIENT_ID = (SELECT PATIENT_ID FROM PATIENT WHERE USER_ID = ?)
            ORDER BY A.APPOINTMENT_ID DESC
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, userID);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setAppointmentID(rs.getInt("APPOINTMENT_ID"));
                appointment.setSlotID(rs.getInt("SLOT_ID"));
                appointment.setDoctorID(rs.getInt("DOCTOR_ID"));
                appointment.setStatus(rs.getString("STATUS"));
                appointment.setDoctorName(rs.getString("DOCTOR_NAME"));
                appointment.setSpeciality(rs.getString("SPECIALITY"));
                appointment.setDate(rs.getString("DATE"));
                appointment.setTime(rs.getString("TIME"));
                appointments.add(appointment);
            }
            return new Response<>(true, "Appointments fetched.", appointments);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, e.getMessage(), null);
        }
    }
    public Response<Void> completeAppointment(int appointmentId) {
        String sql = "UPDATE APPOINTMENT SET STATUS = 'Completed' WHERE APPOINTMENT_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, appointmentId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                return new Response<>(true, "Appointment marked as completed", null);
            } else {
                return new Response<>(false, "Appointment not found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<List<Appointment>> getAppointmentsForPatient(int patientId, int doctorId) {
        String sql = """
            SELECT
                a.APPOINTMENT_ID,
                a.STATUS,
                a.TYPE,
                ds.DATE                                        AS DATE,
                CONCAT(ds.START_TIME, ' - ', ds.END_TIME)     AS SLOT
            FROM APPOINTMENT a
            JOIN DOCTOR_SLOTS ds ON a.SLOT_ID = ds.SLOT_ID
            WHERE a.PATIENT_ID = ?
              AND a.DOCTOR_ID  = ?
            ORDER BY ds.START_TIME ASC
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            stmt.setInt(2, doctorId);
            ResultSet rs = stmt.executeQuery();
            List<Appointment> appointments = new ArrayList<>();
            while (rs.next()) {
                Appointment a = new Appointment();
                a.setAppointmentID(rs.getInt("APPOINTMENT_ID"));
                a.setStatus(rs.getString("STATUS"));
                a.setType(rs.getString("TYPE"));
                a.setDate(rs.getString("DATE"));
                a.setTime(rs.getString("SLOT"));
                appointments.add(a);
            }
            return new Response<>(true, "Appointments fetched successfully", appointments);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

}
