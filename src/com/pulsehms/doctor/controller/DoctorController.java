package com.pulsehms.doctor.controller;

import com.pulsehms.doctor.service.DoctorService;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.time.LocalTime;
import java.util.List;

public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    public Response<Void> sendProfileUpdateRequest(Doctor updatedDoctor) {
        if (updatedDoctor.getSpecialization() == null || updatedDoctor.getSpecialization().isEmpty())
            return new Response<>(false, "Specialization cannot be empty", null);
        if (updatedDoctor.getQualification() == null || updatedDoctor.getQualification().isEmpty())
            return new Response<>(false, "Qualifications cannot be empty", null);
        if (updatedDoctor.getConsultationFee() < 0)
            return new Response<>(false, "Consultation fee cannot be negative", null);
        return doctorService.updateDoctorProfile(updatedDoctor);
    }

    public Response<List<VerificationRequest>> getUnseenVerificationDecisions(int doctorID) {
        Response<List<VerificationRequest>> res = doctorService.showUnseenVerificationRequests();
        if (res.success()) return res;
        else return new Response<>(false, res.message(), null);
    }

    public Response<Void> addRecurringSlot(String dayOfWeek, LocalTime startTime, LocalTime endTime) {
        if (dayOfWeek == null || dayOfWeek.isEmpty())
            return new Response<>(false, "Day of week cannot be empty", null);
        if (startTime == null || endTime == null)
            return new Response<>(false, "Start and end time cannot be empty", null);
        if (!endTime.isAfter(startTime))
            return new Response<>(false, "End time must be after start time", null);

        DoctorRecurringSchedule schedule = new DoctorRecurringSchedule();
        schedule.setDoctorId(Session.getCurrentDoctor().getDoctorID());
        schedule.setDayOfWeek(dayOfWeek);
        schedule.setStartTime(startTime);
        schedule.setEndTime(endTime);
        return doctorService.addRecurringSlot(schedule);
    }

    public Response<List<DoctorRecurringSchedule>> getRecurringSlots() {
        return doctorService.getRecurringSlots();
    }

    public Response<Void> generateSlotsForNextFourWeeks() {
        return doctorService.generateSlotsForNextFourWeeks();
    }

    public Response<Void> removeRecurringSlot(int scheduleId) {
        return doctorService.removeRecurringSlot(scheduleId);
    }

    public Response<List<Patient>> getPatients() {
        return doctorService.getPatients();
    }

    public Response<List<Appointment>> getAppointmentsForPatient(int patientId) {
        return doctorService.getAppointmentsForPatient(patientId);
    }

    public Response<MedicalRecord> getMedicalRecord(int patientID) {
        return doctorService.getMedicalRecord(patientID);
    }

    public Response<Void> addMedicalRecord(int patientID, String type, String content) {
        if (type == null || type.isEmpty())
            return new Response<>(false, "Record type cannot be empty", null);
        if (content == null || content.trim().isEmpty())
            return new Response<>(false, "Content cannot be empty", null);
        return doctorService.addMedicalRecordDetail(patientID, type, content);
    }

    public Response<Void> submitAdmissionDischargeRequest(int patientId, String orderType, String reason) {
        if (patientId <= 0)
            return new Response<>(false, "Invalid patient ID", null);
        if (orderType == null || orderType.isEmpty())
            return new Response<>(false, "Order type cannot be empty", null);
        if (!orderType.equals("Admission") && !orderType.equals("Discharge"))
            return new Response<>(false, "Order type must be 'Admission' or 'Discharge'", null);
        if (reason == null || reason.trim().isEmpty())
            return new Response<>(false, "Reason cannot be empty", null);
        
        return doctorService.submitAdmissionDischargeRequest(patientId, orderType, reason);
    }

    public Response<List<AdmissionDischargeRequest>> getMyAdmissionDischargeRequests() {
        return doctorService.getMyAdmissionDischargeRequests();
    }

    public Response<String> getPatientBedAssignment(int patientId) {
        return doctorService.getPatientBedAssignment(patientId);
    }

    public Response<Prescription> getPrescriptionByAppointment(int appointmentId) {
        return doctorService.getPrescriptionByAppointment(appointmentId);
    }

    public Response<List<PrescriptionDetail>> getPrescriptionDetails(int prescriptionId) {
        return doctorService.getPrescriptionDetails(prescriptionId);
    }

    public Response<Void> updatePrescription(int prescriptionId, List<PrescriptionDetail> prescriptionDetails, String notes) {
        return doctorService.updatePrescription(prescriptionId, prescriptionDetails, notes);
    }

    public Response<List<Medicine>> getAllMedicines() {
        return doctorService.getAllMedicines();
    }

    public Response<String> getPatientName(int patientId) {
        return doctorService.getPatientName(patientId);
    }

    public Response<Void> createPrescription(int appointmentId, List<PrescriptionDetail> prescriptionDetails, String notes) {
        if (prescriptionDetails == null || prescriptionDetails.isEmpty())
            return new Response<>(false, "Prescription items cannot be empty", null);
        
        for (PrescriptionDetail detail : prescriptionDetails) {
            if (detail.getMedicineID() <= 0)
                return new Response<>(false, "Invalid medicine selected", null);
            if (detail.getDosage() == null || detail.getDosage().isEmpty())
                return new Response<>(false, "Dosage cannot be empty", null);
            if (detail.getFrequency() == null || detail.getFrequency().isEmpty())
                return new Response<>(false, "Frequency cannot be empty", null);
            if (detail.getDateStart() == null || detail.getDateEnd() == null)
                return new Response<>(false, "Start and end dates cannot be empty", null);
            if (detail.getDateEnd().isBefore(detail.getDateStart()))
                return new Response<>(false, "End date must be after start date", null);
        }
        
        return doctorService.createPrescription(appointmentId, prescriptionDetails, notes);
    }

    public Response<Void> completeAppointment(int appointmentId) {
        if (appointmentId <= 0)
            return new Response<>(false, "Invalid appointment ID", null);
        
        return doctorService.completeAppointment(appointmentId);
    }
}