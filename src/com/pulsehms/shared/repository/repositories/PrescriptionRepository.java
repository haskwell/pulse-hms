package com.pulsehms.shared.repository.repositories;

import com.pulsehms.shared.model.Medicine;
import com.pulsehms.shared.model.Prescription;
import com.pulsehms.shared.model.PrescriptionDetail;
import com.pulsehms.shared.repository.interfaces.IPrescriptionRepository;
import com.pulsehms.shared.util.Response;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionRepository extends BaseRepository implements IPrescriptionRepository {

    public PrescriptionRepository() {
        super();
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
