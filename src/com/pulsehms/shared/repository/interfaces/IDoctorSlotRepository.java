package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.DoctorRecurringSchedule;
import com.pulsehms.shared.model.DoctorSlot;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface IDoctorSlotRepository {
    Response<Void> addRecurringSlot(DoctorRecurringSchedule schedule);
    Response<List<DoctorRecurringSchedule>> getRecurringSlots(int doctorId);
    Response<Void> generateSlotsForNextFourWeeks(int doctorId);
    Response<Void> removeRecurringSlot(int scheduleId);
    Response<List<DoctorSlot>> getAvailableSlots(int doctorID, String date);
}