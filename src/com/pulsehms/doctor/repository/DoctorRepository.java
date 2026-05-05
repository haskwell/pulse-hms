package com.pulsehms.doctor.repository;

import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.DBConnection;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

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
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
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
            if (rows > 0) return new Response<>(true, "Verification request sent successfully", null);
            else return new Response<>(false, "Failed to send verification request", null);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<List<VerificationRequest>> getUnseenVerificationRequests() {
        String selectSql = """
        SELECT REQUEST_ID, REQUEST_STATUS, REJECTION_REASON
        FROM VERIFICATION_REQUEST
        WHERE DOCTOR_ID = ? AND REQUEST_STATUS != 'Pending' AND IS_SEEN = FALSE
        """;
        String updateSql = """
        UPDATE VERIFICATION_REQUEST
        SET IS_SEEN = TRUE
        WHERE DOCTOR_ID = ? AND REQUEST_STATUS != 'Pending' AND IS_SEEN = FALSE
        """;
        try {
            conn.setAutoCommit(false);
            List<VerificationRequest> requests = new ArrayList<>();
            PreparedStatement selectStmt = conn.prepareStatement(selectSql);
            selectStmt.setInt(1, Session.getCurrentDoctor().getDoctorID());
            ResultSet rs = selectStmt.executeQuery();
            while (rs.next()) {
                VerificationRequest vr = new VerificationRequest();
                vr.setRequestID(rs.getInt("REQUEST_ID"));
                vr.setRequestStatus(rs.getString("REQUEST_STATUS"));
                vr.setRejectionReason(rs.getString("REJECTION_REASON"));
                requests.add(vr);
            }
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setInt(1, Session.getCurrentDoctor().getDoctorID());
            updateStmt.executeUpdate();
            conn.commit();
            return new Response<>(true, "Fetched unseen requests", requests);
        } catch (Exception e) {
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    public Response<Void> addRecurringSlot(DoctorRecurringSchedule schedule) {
        String sql = """
        INSERT INTO DOCTOR_RECURRING_SCHEDULE (DOCTOR_ID, DAY_OF_WEEK, START_TIME, END_TIME)
        VALUES (?, ?, ?, ?)
        """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, schedule.getDoctorId());
            stmt.setString(2, schedule.getDayOfWeek());
            stmt.setString(3, schedule.getStartTime().toString());
            stmt.setString(4, schedule.getEndTime().toString());
            int rows = stmt.executeUpdate();
            if (rows > 0) return new Response<>(true, "Recurring slot added", null);
            else return new Response<>(false, "Failed to add recurring slot", null);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<List<DoctorRecurringSchedule>> getRecurringSlots(int doctorId) {
        String sql = "SELECT * FROM DOCTOR_RECURRING_SCHEDULE WHERE DOCTOR_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
            List<DoctorRecurringSchedule> slots = new ArrayList<>();
            while (rs.next()) {
                DoctorRecurringSchedule s = new DoctorRecurringSchedule();
                s.setScheduleId(rs.getInt("SCHEDULE_ID"));
                s.setDoctorId(rs.getInt("DOCTOR_ID"));
                s.setDayOfWeek(rs.getString("DAY_OF_WEEK"));
                s.setStartTime(rs.getTime("START_TIME").toLocalTime());
                s.setEndTime(rs.getTime("END_TIME").toLocalTime());
                slots.add(s);
            }
            return new Response<>(true, "Fetched recurring slots", slots);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<Void> generateSlotsForNextFourWeeks(int doctorId) {
        String fetchSchedule = "SELECT * FROM DOCTOR_RECURRING_SCHEDULE WHERE DOCTOR_ID = ?";
        String insertSlot = """
        INSERT IGNORE INTO DOCTOR_SLOTS (DOCTOR_ID, START_TIME, END_TIME, DATE)
        VALUES (?, ?, ?, ?)
        """;
        try {
            PreparedStatement fetchStmt = conn.prepareStatement(fetchSchedule);
            PreparedStatement insertStmt = conn.prepareStatement(insertSlot);

            fetchStmt.setInt(1, doctorId);
            ResultSet rs = fetchStmt.executeQuery();
            List<DoctorRecurringSchedule> schedules = new ArrayList<>();
            while (rs.next()) {
                DoctorRecurringSchedule s = new DoctorRecurringSchedule();
                s.setDayOfWeek(rs.getString("DAY_OF_WEEK"));
                s.setStartTime(rs.getTime("START_TIME").toLocalTime());
                s.setEndTime(rs.getTime("END_TIME").toLocalTime());
                schedules.add(s);
            }

            LocalDate today = LocalDate.now();
            for (int i = 0; i < 28; i++) {
                LocalDate date = today.plusDays(i);
                String dayName = date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
                for (DoctorRecurringSchedule s : schedules) {
                    if (s.getDayOfWeek().equalsIgnoreCase(dayName)) {
                        insertStmt.setInt(1, doctorId);
                        insertStmt.setString(2, s.getStartTime().toString());
                        insertStmt.setString(3, s.getEndTime().toString());
                        insertStmt.setDate(4, Date.valueOf(date));
                        insertStmt.addBatch();
                    }
                }
            }
            insertStmt.executeBatch();
            return new Response<>(true, "Slots generated", null);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<Void> removeRecurringSlot(int scheduleId) {
        String sql = "DELETE FROM DOCTOR_RECURRING_SCHEDULE WHERE SCHEDULE_ID = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, scheduleId);
            int rows = stmt.executeUpdate();
            if (rows > 0) return new Response<>(true, "Slot removed", null);
            else return new Response<>(false, "Slot not found", null);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<List<Patient>> getPatients(int doctorId) {
        String sql = """
            SELECT DISTINCT
                p.PATIENT_ID,
                u.FIRST_NAME,
                u.LAST_NAME,
                p.DOB,
                u.GENDER,
                u.PHONE_NUMBER
            FROM PATIENT p
            JOIN USERS u ON p.USER_ID = u.USER_ID
            WHERE (
                -- Patient has scheduled appointments with this doctor
                EXISTS (
                    SELECT 1 FROM APPOINTMENT a 
                    WHERE a.PATIENT_ID = p.PATIENT_ID 
                      AND a.DOCTOR_ID = ? 
                      AND a.STATUS = 'Scheduled'
                )
                OR
                -- Patient is admitted under this doctor
                EXISTS (
                    SELECT 1 FROM ADMISSION_DISCHARGE_REQUEST adr
                    WHERE adr.PATIENT_ID = p.PATIENT_ID
                      AND adr.DOCTOR_ID = ?
                      AND adr.ORDER_STATUS = 'Approved'
                      AND adr.ORDER_TYPE = 'Admission'
                      AND NOT EXISTS (
                          SELECT 1 FROM ADMISSION_DISCHARGE_REQUEST discharge_req
                          WHERE discharge_req.PATIENT_ID = adr.PATIENT_ID
                            AND discharge_req.ORDER_STATUS = 'Approved'
                            AND discharge_req.ORDER_TYPE = 'Discharge'
                            AND discharge_req.PROCESSED_AT > adr.PROCESSED_AT
                      )
                )
            )
            ORDER BY u.FIRST_NAME ASC
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, doctorId);
            stmt.setInt(2, doctorId);
            ResultSet rs = stmt.executeQuery();
            List<Patient> patients = new ArrayList<>();
            while (rs.next()) {
                Patient p = new Patient();
                p.setPatientID(rs.getInt("PATIENT_ID"));
                p.setFirstName(rs.getString("FIRST_NAME"));
                p.setLastName(rs.getString("LAST_NAME"));
                p.setDob(rs.getDate("DOB").toLocalDate());
                p.setGender(rs.getString("GENDER"));
                p.setPhoneNumber(rs.getString("PHONE_NUMBER"));
                patients.add(p);
            }
            return new Response<>(true, "Patients fetched successfully", patients);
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

    // Fetches the single medical record header + all its details for a patient
    public Response<MedicalRecord> getMedicalRecord(int patientID) {
        String recordSql = """
            SELECT RECORD_ID, PATIENT_ID, TITLE, CREATED_AT
            FROM MEDICAL_RECORD
            WHERE PATIENT_ID = ?
            """;
        String detailSql = """
            SELECT RECORD_DETAIL_ID, TYPE, RECORD_ID, CONTENT
            FROM MEDICAL_RECORD_DETAIL
            WHERE RECORD_ID = ?
            """;
        try {
            MedicalRecord record = null;

            PreparedStatement recordStmt = conn.prepareStatement(recordSql);
            recordStmt.setInt(1, patientID);
            ResultSet rs = recordStmt.executeQuery();
            if (rs.next()) {
                record = new MedicalRecord();
                record.setRecordId(rs.getInt("RECORD_ID"));
                record.setPatientId(rs.getInt("PATIENT_ID"));
                record.setTitle(rs.getString("TITLE"));
                record.setCreatedAt(rs.getTimestamp("CREATED_AT").toLocalDateTime());
            }

            if (record == null) {
                return new Response<>(false, "No medical record found for this patient", null);
            }

            PreparedStatement detailStmt = conn.prepareStatement(detailSql);
            detailStmt.setInt(1, record.getRecordId());
            ResultSet detailRs = detailStmt.executeQuery();
            List<MedicalRecordDetail> details = new ArrayList<>();
            while (detailRs.next()) {
                MedicalRecordDetail detail = new MedicalRecordDetail();
                detail.setRecordDetailId(detailRs.getInt("RECORD_DETAIL_ID"));
                detail.setType(MedicalRecordDetail.RecordType.valueOf(detailRs.getString("TYPE")));
                detail.setRecordId(detailRs.getInt("RECORD_ID"));
                detail.setContent(detailRs.getString("CONTENT"));
                details.add(detail);
            }
            record.setDetails(details);

            return new Response<>(true, "Medical record fetched successfully", record);

        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    // Looks up the patient's RECORD_ID then inserts a new detail row
    public Response<Void> addMedicalRecordDetail(int patientID, String type, String content) {
        String getRecordIdSql = "SELECT RECORD_ID FROM MEDICAL_RECORD WHERE PATIENT_ID = ?";
        String insertDetailSql = """
            INSERT INTO MEDICAL_RECORD_DETAIL (TYPE, RECORD_ID, CONTENT)
            VALUES (?, ?, ?)
            """;
        try {
            int recordId;
            PreparedStatement getStmt = conn.prepareStatement(getRecordIdSql);
            getStmt.setInt(1, patientID);
            ResultSet rs = getStmt.executeQuery();
            if (!rs.next()) {
                return new Response<>(false, "No medical record found for patient ID " + patientID, null);
            }
            recordId = rs.getInt("RECORD_ID");

            PreparedStatement insertStmt = conn.prepareStatement(insertDetailSql);
            insertStmt.setString(1, type);
            insertStmt.setInt(2, recordId);
            insertStmt.setString(3, content);
            int rows = insertStmt.executeUpdate();
            if (rows > 0) return new Response<>(true, "Record detail added successfully", null);
            else return new Response<>(false, "Failed to add record detail", null);

        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<Void> submitAdmissionDischargeRequest(int patientId, String orderType, String reason) {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        String sql = """
            INSERT INTO ADMISSION_DISCHARGE_REQUEST (PATIENT_ID, DOCTOR_ID, ORDER_TYPE, ORDER_STATUS)
            VALUES (?, ?, ?, 'Pending')
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            stmt.setInt(2, doctorId);
            stmt.setString(3, orderType);
            int rows = stmt.executeUpdate();
            if (rows > 0) return new Response<>(true, "Request submitted successfully", null);
            else return new Response<>(false, "Failed to submit request", null);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<List<Medicine>> getAllMedicines() {
        String sql = "SELECT * FROM MEDICINE ORDER BY NAME ASC";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            List<Medicine> medicines = new ArrayList<>();
            while (rs.next()) {
                Medicine m = new Medicine();
                m.setMedicineID(rs.getInt("MEDICINE_ID"));
                m.setName(rs.getString("NAME"));
                m.setBrandName(rs.getString("BRAND_NAME"));
                m.setUnit(rs.getString("UNIT"));
                m.setPotency(rs.getString("POTENCY"));
                m.setStockQuantity(rs.getInt("STOCK_QUANTITY"));
                medicines.add(m);
            }
            return new Response<>(true, "Medicines fetched successfully", medicines);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<List<AdmissionDischargeRequest>> getMyAdmissionDischargeRequests() {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        List<AdmissionDischargeRequest> requests = new ArrayList<>();
        String sql = """
            SELECT ORDER_ID, PATIENT_ID, DOCTOR_ID, ORDER_TYPE, ORDER_STATUS, REQUESTED_AT
            FROM ADMISSION_DISCHARGE_REQUEST
            WHERE DOCTOR_ID = ?
            ORDER BY REQUESTED_AT DESC
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AdmissionDischargeRequest request = new AdmissionDischargeRequest(
                    rs.getInt("ORDER_ID"),
                    rs.getInt("PATIENT_ID"),
                    rs.getInt("DOCTOR_ID"),
                    rs.getString("ORDER_TYPE"),
                    rs.getString("ORDER_STATUS"),
                    rs.getTimestamp("REQUESTED_AT").toLocalDateTime()
                );
                requests.add(request);
            }
            return new Response<>(true, "Requests retrieved successfully", requests);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<String> getPatientName(int patientId) {
        String sql = """
            SELECT CONCAT(u.FIRST_NAME, ' ', u.LAST_NAME) AS FULL_NAME
            FROM USERS u
            JOIN PATIENT p ON u.USER_ID = p.USER_ID
            WHERE p.PATIENT_ID = ?
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Response<>(true, "Patient name fetched", rs.getString("FULL_NAME"));
            } else {
                return new Response<>(false, "Patient not found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<String> getPatientBedAssignment(int patientId) {
        String sql = """
            SELECT b.LOCATION
            FROM BED b
            JOIN ADMISSION_DISCHARGE_REQUEST adr ON b.BED_ID = adr.BED_ID
            WHERE adr.PATIENT_ID = ? 
              AND adr.ORDER_STATUS = 'Approved'
              AND adr.ORDER_TYPE = 'Admission'
              AND b.STATUS = 'Occupied'
              AND NOT EXISTS (
                  SELECT 1 FROM ADMISSION_DISCHARGE_REQUEST discharge_req
                  WHERE discharge_req.PATIENT_ID = adr.PATIENT_ID
                    AND discharge_req.ORDER_STATUS = 'Approved'
                    AND discharge_req.ORDER_TYPE = 'Discharge'
                    AND discharge_req.PROCESSED_AT > adr.PROCESSED_AT
              )
            ORDER BY adr.PROCESSED_AT DESC
            LIMIT 1
            """;
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String bedLocation = rs.getString("LOCATION");
                return new Response<>(true, "Bed assignment found", bedLocation);
            } else {
                return new Response<>(true, "No bed assignment found", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }
    public Response<Void> createPrescription(int appointmentId, List<PrescriptionDetail> prescriptionDetails, String notes) {
        String insertPrescriptionSql = """
            INSERT INTO PRESCRIPTION (APPOINTMENT_ID, NOTES)
            VALUES (?, ?)
            """;
        String insertDetailSql = """
            INSERT INTO PRESCRIPTION_DETAIL (PRES_ID, MEDICINE_ID, DOSAGE, FREQUENCY, DATE_START, DATE_END)
            VALUES (?, ?, ?, ?, ?, ?)
            """;
        
        try {
            conn.setAutoCommit(false);
            
            int prescriptionId;
            PreparedStatement presStmt = conn.prepareStatement(insertPrescriptionSql, PreparedStatement.RETURN_GENERATED_KEYS);
            presStmt.setInt(1, appointmentId);
            presStmt.setString(2, notes);
            int rows = presStmt.executeUpdate();
            if (rows > 0) {
                ResultSet rs = presStmt.getGeneratedKeys();
                if (rs.next()) {
                    prescriptionId = rs.getInt(1);
                } else {
                    conn.rollback();
                    return new Response<>(false, "Failed to create prescription header", null);
                }
            } else {
                conn.rollback();
                return new Response<>(false, "Failed to create prescription", null);
            }

            PreparedStatement detailStmt = conn.prepareStatement(insertDetailSql);
            for (PrescriptionDetail detail : prescriptionDetails) {
                detailStmt.setInt(1, prescriptionId);
                detailStmt.setInt(2, detail.getMedicineID());
                detailStmt.setString(3, detail.getDosage());
                detailStmt.setString(4, detail.getFrequency());
                detailStmt.setDate(5, Date.valueOf(detail.getDateStart()));
                detailStmt.setDate(6, Date.valueOf(detail.getDateEnd()));
                detailStmt.addBatch();
            }
            detailStmt.executeBatch();

            conn.commit();
            return new Response<>(true, "Prescription created successfully", null);
            
        } catch (Exception e) {
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        } finally {
            try { conn.setAutoCommit(true); } catch (Exception e) { e.printStackTrace(); }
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

    public Response<Prescription> getPrescriptionByAppointment(int appointmentId) {
        String sql = """
            SELECT p.PRES_ID, p.APPOINTMENT_ID, p.PRESCRIBED_AT, p.NOTES
            FROM PRESCRIPTION p
            WHERE p.APPOINTMENT_ID = ?
            """;
        
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, appointmentId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Prescription prescription = new Prescription();
                prescription.setPresID(rs.getInt("PRES_ID"));
                prescription.setAppointmentID(rs.getInt("APPOINTMENT_ID"));
                prescription.setPrescribedAt(rs.getTimestamp("PRESCRIBED_AT").toLocalDateTime());
                prescription.setNotes(rs.getString("NOTES"));
                rs.close();
                stmt.close();
                return new Response<>(true, "Prescription found", prescription);
            } else {
                rs.close();
                stmt.close();
                return new Response<>(false, "No prescription found for this appointment", null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<List<PrescriptionDetail>> getPrescriptionDetails(int prescriptionId) {
        List<PrescriptionDetail> details = new ArrayList<>();
        String sql = """
            SELECT pd.PRES_DETAIL_ID, pd.PRES_ID, pd.MEDICINE_ID, pd.DOSAGE, 
                   pd.FREQUENCY, pd.DATE_START, pd.DATE_END,
                   m.NAME, m.BRAND_NAME, m.POTENCY, m.UNIT
            FROM PRESCRIPTION_DETAIL pd
            JOIN MEDICINE m ON pd.MEDICINE_ID = m.MEDICINE_ID
            WHERE pd.PRES_ID = ?
            ORDER BY pd.PRES_DETAIL_ID
            """;
        
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, prescriptionId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                PrescriptionDetail detail = new PrescriptionDetail();
                detail.setPresDetailID(rs.getInt("PRES_DETAIL_ID"));
                detail.setPresID(rs.getInt("PRES_ID"));
                detail.setMedicineID(rs.getInt("MEDICINE_ID"));
                detail.setDosage(rs.getString("DOSAGE"));
                detail.setFrequency(rs.getString("FREQUENCY"));
                detail.setDateStart(rs.getDate("DATE_START").toLocalDate());
                detail.setDateEnd(rs.getDate("DATE_END").toLocalDate());
                
                // Create Medicine object
                Medicine medicine = new Medicine();
                medicine.setMedicineID(rs.getInt("MEDICINE_ID"));
                medicine.setName(rs.getString("NAME"));
                medicine.setBrandName(rs.getString("BRAND_NAME"));
                medicine.setPotency(rs.getString("POTENCY"));
                medicine.setUnit(rs.getString("UNIT"));
                detail.setMedicine(medicine);
                
                details.add(detail);
            }
            rs.close();
            stmt.close();
            return new Response<>(true, "Prescription details retrieved", details);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        }
    }

    public Response<Void> updatePrescription(int prescriptionId, List<PrescriptionDetail> prescriptionDetails, String notes) {
        String updatePrescriptionSql = """
            UPDATE PRESCRIPTION 
            SET NOTES = ?, PRESCRIBED_AT = NOW()
            WHERE PRES_ID = ?
            """;
        String deleteDetailsSql = """
            DELETE FROM PRESCRIPTION_DETAIL 
            WHERE PRES_ID = ?
            """;
        String insertDetailSql = """
            INSERT INTO PRESCRIPTION_DETAIL (PRES_ID, MEDICINE_ID, DOSAGE, FREQUENCY, DATE_START, DATE_END)
            VALUES (?, ?, ?, ?, ?, ?)
            """;
        
        PreparedStatement updateStmt = null;
        PreparedStatement deleteStmt = null;
        PreparedStatement detailStmt = null;
        
        try {
            conn.setAutoCommit(false);
            
            // Update prescription header
            updateStmt = conn.prepareStatement(updatePrescriptionSql);
            updateStmt.setString(1, notes);
            updateStmt.setInt(2, prescriptionId);
            updateStmt.executeUpdate();
            
            // Delete existing details
            deleteStmt = conn.prepareStatement(deleteDetailsSql);
            deleteStmt.setInt(1, prescriptionId);
            deleteStmt.executeUpdate();
            
            // Insert new details
            detailStmt = conn.prepareStatement(insertDetailSql);
            for (PrescriptionDetail detail : prescriptionDetails) {
                detailStmt.setInt(1, prescriptionId);
                detailStmt.setInt(2, detail.getMedicineID());
                detailStmt.setString(3, detail.getDosage());
                detailStmt.setString(4, detail.getFrequency());
                detailStmt.setDate(5, Date.valueOf(detail.getDateStart()));
                detailStmt.setDate(6, Date.valueOf(detail.getDateEnd()));
                detailStmt.addBatch();
            }
            detailStmt.executeBatch();

            conn.commit();
            return new Response<>(true, "Prescription updated successfully", null);
            
        } catch (Exception e) {
            try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return new Response<>(false, "Database error: " + e.getMessage(), null);
        } finally {
            try { 
                if (updateStmt != null) updateStmt.close();
                if (deleteStmt != null) deleteStmt.close();
                if (detailStmt != null) detailStmt.close();
                conn.setAutoCommit(true); 
            } catch (Exception ex) { ex.printStackTrace(); }
        }
    }
}