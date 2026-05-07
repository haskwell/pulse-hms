package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.Appointment;
import com.pulsehms.shared.util.Response;
import java.util.List;

public interface IAppointmentRepository {
    Response<Void> bookAppointment(int doctorID, int slotID, int patientID, int bookedByUserID);
    Response<Void> bookAppointment(int doctorID, int slotID, int userID);
    Response<Void> cancelAppointment(int appointmentID);
    Response<List<Appointment>> getMyAppointments(int patientID);
    Response<List<Appointment>> getAppointmentsForPatient(int patientId, int doctorId);
    Response<Void> completeAppointment(int appointmentId);
}