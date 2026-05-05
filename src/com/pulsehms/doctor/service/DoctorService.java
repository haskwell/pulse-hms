package com.pulsehms.doctor.service;

import com.pulsehms.doctor.repository.DoctorRepository;
import com.pulsehms.shared.model.*;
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
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorRepository.getRecurringSlots(doctorId);
    }

    public Response<Void> generateSlotsForNextFourWeeks() {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorRepository.generateSlotsForNextFourWeeks(doctorId);
    }

    public Response<Void> removeRecurringSlot(int scheduleId) {
        return doctorRepository.removeRecurringSlot(scheduleId);
    }

    public Response<List<Patient>> getPatients() {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorRepository.getPatients(doctorId);
    }

    public Response<List<Appointment>> getAppointmentsForPatient(int patientId) {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorRepository.getAppointmentsForPatient(patientId, doctorId);
    }

    public Response<MedicalRecord> getMedicalRecord(int patientID) {
        return doctorRepository.getMedicalRecord(patientID);
    }

    public Response<Void> addMedicalRecordDetail(int patientID, String type, String content) {
        return doctorRepository.addMedicalRecordDetail(patientID, type, content);
    }

    public Response<Void> submitAdmissionDischargeRequest(int patientId, String orderType, String reason) {
        return doctorRepository.submitAdmissionDischargeRequest(patientId, orderType, reason);
    }

    public Response<List<AdmissionDischargeRequest>> getMyAdmissionDischargeRequests() {
        return doctorRepository.getMyAdmissionDischargeRequests();
    }

    public Response<String> getPatientBedAssignment(int patientId) {
        return doctorRepository.getPatientBedAssignment(patientId);
    }

    public Response<List<Medicine>> getAllMedicines() {
        return doctorRepository.getAllMedicines();
    }

    public Response<String> getPatientName(int patientId) {
        return doctorRepository.getPatientName(patientId);
    }

    public Response<Void> createPrescription(int appointmentId, List<PrescriptionDetail> prescriptionDetails, String notes) {
        return doctorRepository.createPrescription(appointmentId, prescriptionDetails, notes);
    }

    public Response<Prescription> getPrescriptionByAppointment(int appointmentId) {
        return doctorRepository.getPrescriptionByAppointment(appointmentId);
    }

    public Response<List<PrescriptionDetail>> getPrescriptionDetails(int prescriptionId) {
        return doctorRepository.getPrescriptionDetails(prescriptionId);
    }

    public Response<Void> updatePrescription(int prescriptionId, List<PrescriptionDetail> prescriptionDetails, String notes) {
        if (prescriptionId <= 0)
            return new Response<>(false, "Invalid prescription ID", null);
        if (prescriptionDetails == null || prescriptionDetails.isEmpty())
            return new Response<>(false, "Prescription details cannot be empty", null);
        
        return doctorRepository.updatePrescription(prescriptionId, prescriptionDetails, notes);
    }

    public Response<Void> completeAppointment(int appointmentId) {
        if (appointmentId <= 0)
            return new Response<>(false, "Invalid appointment ID", null);
        
        return doctorRepository.completeAppointment(appointmentId);
    }
}