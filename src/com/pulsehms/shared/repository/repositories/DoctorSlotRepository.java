package com.pulsehms.shared.repository.repositories;

import com.pulsehms.shared.model.DoctorRecurringSchedule;
import com.pulsehms.shared.model.DoctorSlot;
import com.pulsehms.shared.repository.interfaces.IDoctorSlotRepository;
import com.pulsehms.shared.util.Response;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DoctorSlotRepository extends BaseRepository implements IDoctorSlotRepository {

    public DoctorSlotRepository() {
        super();
    }

    public Response<List<DoctorSlot>> getAvailableSlots(int doctorID, String date) {
        List<DoctorSlot> slots = new ArrayList<>();
        StringBuilder query = new StringBuilder("""
        SELECT SLOT_ID, DOCTOR_ID, START_TIME, END_TIME, DATE
        FROM DOCTOR_SLOTS
        WHERE DOCTOR_ID = ? AND IS_BOOKED = 0
        """);
        if (date != null && !date.trim().isEmpty())
            query.append(" AND DATE = ?");
        try {
            PreparedStatement stmt = conn.prepareStatement(query.toString());
            stmt.setInt(1, doctorID);
            if (date != null && !date.trim().isEmpty())
                stmt.setDate(2, Date.valueOf(LocalDate.parse(date)));
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                DoctorSlot slot = new DoctorSlot();
                slot.setSlotID(rs.getInt("SLOT_ID"));
                slot.setDoctorID(rs.getInt("DOCTOR_ID"));
                slot.setStartTime(rs.getTime("START_TIME").toLocalTime());
                slot.setEndTime(rs.getTime("END_TIME").toLocalTime());
                slot.setDate(rs.getDate("DATE").toLocalDate());
                slots.add(slot);
            }
            return new Response<>(true, "Slots fetched.", slots);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, e.getMessage(), null);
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

}
