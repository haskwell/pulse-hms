package com.pulsehms.doctor.service;

import com.pulsehms.doctor.repository.DoctorRepository;
import com.pulsehms.shared.model.Appointment;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.DoctorRecurringSchedule;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.model.VerificationRequest;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.util.List;

public class DoctorService {

    DoctorRepository doctorRepository = new DoctorRepository();

    public Response<Void> updateDoctorProfile(Doctor updatedDoctor) {
        Doctor currentDoctor = Session.getCurrentDoctor();
        return doctorRepository.sendVerificationRequest(updatedDoctor, currentDoctor);
    }

    public Response<List<VerificationRequest>> showUnseenVerificationRequests() {
        return doctorRepository.getUnseenVerificationRequests();
    }

    public Response<Void> addRecurringSlot(DoctorRecurringSchedule schedule) {
        return doctorRepository.addRecurringSlot(schedule);
    }

    public Response<List<DoctorRecurringSchedule>> getRecurringSlots() {
        assert Session.getCurrentDoctor() != null;
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorRepository.getRecurringSlots(doctorId);
    }

    public Response<Void> generateSlotsForNextFourWeeks() {
        assert Session.getCurrentDoctor() != null;
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorRepository.generateSlotsForNextFourWeeks(doctorId);
    }

    public Response<Void> removeRecurringSlot(int scheduleId) {
        return doctorRepository.removeRecurringSlot(scheduleId);
    }

    public Response<List<Patient>> getPatients() {
        assert Session.getCurrentDoctor() != null;
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorRepository.getPatients(doctorId);
    }

    public Response<List<Appointment>> getAppointmentsForPatient(int patientId) {
        assert Session.getCurrentDoctor() != null;
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorRepository.getAppointmentsForPatient(patientId, doctorId);
    }
}