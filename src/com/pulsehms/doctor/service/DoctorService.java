package com.pulsehms.doctor.service;

import com.pulsehms.shared.model.*;
import com.pulsehms.shared.repository.interfaces.*;
import com.pulsehms.shared.repository.repositories.*;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.util.List;

public class DoctorService {

    private final IVerificationRequestRepository verificationRequestRepository;
    private final IDoctorSlotRepository doctorSlotRepository;
    private final IAppointmentRepository appointmentRepository;
    private final IPatientRepository patientRepository;
    private final IAdmissionDischargeRepository  admissionDischargeRepository;
    private final IPrescriptionRepository prescriptionRepository;

    public DoctorService(
            IVerificationRequestRepository verificationRequestRepository,
            IDoctorSlotRepository doctorSlotRepository,
            IAppointmentRepository appointmentRepository,
            IPatientRepository patientRepository,
            IAdmissionDischargeRepository admissionDischargeRepository,
            IPrescriptionRepository prescriptionRepository
    ) {
        this.verificationRequestRepository = verificationRequestRepository;
        this.doctorSlotRepository = doctorSlotRepository;
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.admissionDischargeRepository = admissionDischargeRepository;
        this.prescriptionRepository = prescriptionRepository;
    }

    public Response<Void> updateDoctorProfile(Doctor updatedDoctor) {
        Doctor currentDoctor = Session.getCurrentDoctor();
        return verificationRequestRepository.sendVerificationRequest(updatedDoctor, currentDoctor);
    }

    public Response<List<VerificationRequest>> showUnseenVerificationRequests() {
        assert Session.getCurrentDoctor() != null;
        int doctorID = Session.getCurrentDoctor().getDoctorID();
        return verificationRequestRepository.getUnseenVerificationRequests(doctorID);
    }

    public Response<Void> addRecurringSlot(DoctorRecurringSchedule schedule) {
        return doctorSlotRepository.addRecurringSlot(schedule);
    }

    public Response<List<DoctorRecurringSchedule>> getRecurringSlots() {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorSlotRepository.getRecurringSlots(doctorId);
    }

    public Response<Void> generateSlotsForNextFourWeeks() {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return doctorSlotRepository.generateSlotsForNextFourWeeks(doctorId);
    }

    public Response<Void> removeRecurringSlot(int scheduleId) {
        return doctorSlotRepository.removeRecurringSlot(scheduleId);
    }

    public Response<List<Patient>> getPatients() {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return patientRepository.getPatients(doctorId);
    }

    public Response<List<Appointment>> getAppointmentsForPatient(int patientId) {
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return appointmentRepository.getAppointmentsForPatient(patientId, doctorId);
    }

    public Response<MedicalRecord> getMedicalRecord(int patientID) {
        return patientRepository.getMedicalRecord(patientID);
    }

    public Response<Void> addMedicalRecordDetail(int patientID, String type, String content) {
        return patientRepository.addMedicalRecordDetail(patientID, type, content);
    }

    public Response<Void> submitAdmissionDischargeRequest(int patientId, String orderType, String reason) {
        assert Session.getCurrentDoctor() != null;
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return admissionDischargeRepository.submitAdmissionDischargeRequest(patientId, orderType, reason, doctorId);
    }

    public Response<List<AdmissionDischargeRequest>> getMyAdmissionDischargeRequests() {
        assert Session.getCurrentDoctor() != null;
        int doctorId = Session.getCurrentDoctor().getDoctorID();
        return admissionDischargeRepository.getMyAdmissionDischargeRequests(doctorId);
    }

    public Response<String> getPatientBedAssignment(int patientId) {
        return admissionDischargeRepository.getPatientBedAssignment(patientId);
    }

    public Response<List<Medicine>> getAllMedicines() {
        return prescriptionRepository.getAllMedicines();
    }

    public Response<String> getPatientName(int patientId) {
        return patientRepository.getPatientName(patientId);
    }

    public Response<Void> createPrescription(int appointmentId, List<PrescriptionDetail> prescriptionDetails, String notes) {
        return prescriptionRepository.createPrescription(appointmentId, prescriptionDetails, notes);
    }

    public Response<Prescription> getPrescriptionByAppointment(int appointmentId) {
        return prescriptionRepository.getPrescriptionByAppointment(appointmentId);
    }

    public Response<List<PrescriptionDetail>> getPrescriptionDetails(int prescriptionId) {
        return prescriptionRepository.getPrescriptionDetails(prescriptionId);
    }

    public Response<Void> updatePrescription(int prescriptionId, List<PrescriptionDetail> prescriptionDetails, String notes) {
        if (prescriptionId <= 0)
            return new Response<>(false, "Invalid prescription ID", null);
        if (prescriptionDetails == null || prescriptionDetails.isEmpty())
            return new Response<>(false, "Prescription details cannot be empty", null);
        
        return prescriptionRepository.updatePrescription(prescriptionId, prescriptionDetails, notes);
    }

    public Response<Void> completeAppointment(int appointmentId) {
        if (appointmentId <= 0)
            return new Response<>(false, "Invalid appointment ID", null);
        
        return appointmentRepository.completeAppointment(appointmentId);
    }
}