package com.pulsehms.controller;

import com.pulsehms.model.User;
//import com.pulsehms.model.Prescription;
//import com.pulsehms.model.MedicalRecord;
//import com.pulsehms.model.Admission;
//import com.pulsehms.service.DoctorService;
import com.pulsehms.util.Response;

import java.util.List;

public class DoctorController {

    //DoctorService doctorService = new DoctorService();

    // ── SHARED ──────────────────────────────────────────────────────────────

    public Response<Void> logout() {
        // TODO: doctorService.logout()
        return new Response<>(true, "Logged out successfully", null);
    }

    public Response<List<User>> searchPatient(String query) {
        if (query == null || query.isBlank())
            return new Response<>(false, "Search query cannot be empty", null);
        // TODO: doctorService.searchPatient(query)
        return new Response<>(true, "Search successful", null);
    }

    // ── DASHBOARD ────────────────────────────────────────────────────────────

    public Response<Void> refresh() {
        // TODO: doctorService.refreshDashboard()
        return new Response<>(true, "Refreshed", null);
    }

    // ── PATIENT RECORDS (UC-5, UC-8) ─────────────────────────────────────────

    public Response<MedicalRecord> viewPatientRecord(String patientId) {
        if (patientId == null || patientId.isBlank())
            return new Response<>(false, "No patient selected", null);
        // TODO: doctorService.getPatientProfile(patientId)
        return new Response<>(true, "Record retrieved", null);
    }

    public Response<MedicalRecord> addPatientRecord(String patientId, String diagnosis,
                                                    String notes, String date) {
        if (patientId == null || patientId.isBlank())
            return new Response<>(false, "No patient selected", null);
        if (diagnosis == null || diagnosis.isBlank())
            return new Response<>(false, "Diagnosis cannot be empty", null);
        if (date == null || date.isBlank())
            return new Response<>(false, "Date cannot be empty", null);
        if (!date.matches("^\\d{4}-\\d{2}-\\d{2}$"))
            return new Response<>(false, "Date must follow format: YYYY-MM-DD", null);
        // TODO: doctorService.addHistoryEntry(patientId, diagnosis, notes, date)
        return new Response<>(true, "Record added", null);
    }

    // ── PRESCRIPTION (UC-7) ───────────────────────────────────────────────────

    public Response<Prescription> generatePrescription(String patientId,
                                                       List<String> medicineNames,
                                                       List<String> dosages,
                                                       String instructions) {
        if (patientId == null || patientId.isBlank())
            return new Response<>(false, "No patient selected", null);
        if (medicineNames == null || medicineNames.isEmpty())
            return new Response<>(false, "At least one medicine must be added", null);
        if (dosages == null || dosages.size() != medicineNames.size())
            return new Response<>(false, "Each medicine must have a dosage", null);
        for (String dosage : dosages) {
            if (dosage == null || dosage.isBlank())
                return new Response<>(false, "Dosage cannot be empty", null);
        }
        // TODO: doctorService.createPrescription(patientId, medicineNames, dosages, instructions)
        return new Response<>(true, "Prescription generated", null);
    }

    public Response<Void> removeMedicine(List<String> medicineNames, String medicineToRemove) {
        if (medicineNames == null || medicineNames.isEmpty())
            return new Response<>(false, "No medicines in the list", null);
        if (medicineToRemove == null || medicineToRemove.isBlank())
            return new Response<>(false, "No medicine selected for removal", null);
        if (!medicineNames.contains(medicineToRemove))
            return new Response<>(false, "Selected medicine not found in list", null);
        // TODO: remove from local list in UI or pass back updated list
        return new Response<>(true, "Medicine removed", null);
    }

    // ── ADMISSION / DISCHARGE (UC-9) ──────────────────────────────────────────

    public Response<Admission> submitAdmissionDischargeRequest(String patientId, String orderType) {
        if (patientId == null || patientId.isBlank())
            return new Response<>(false, "No patient selected", null);
        if (orderType == null || orderType.isBlank())
            return new Response<>(false, "Order type must be selected", null);
        if (!orderType.equalsIgnoreCase("ADMISSION") && !orderType.equalsIgnoreCase("DISCHARGE"))
            return new Response<>(false, "Order type must be ADMISSION or DISCHARGE", null);
        // TODO: doctorService.submitAdmissionDischargeRequest(patientId, orderType)
        return new Response<>(true, "Request submitted", null);
    }

    // ── PROFILE SETTINGS (UC-6) ───────────────────────────────────────────────

    public Response<Void> submitProfileChanges(String doctorId, String name, String email,
                                               String phone, String specialization) {
        if (doctorId == null || doctorId.isBlank())
            return new Response<>(false, "Doctor ID is missing", null);
        if (name == null || name.isBlank())
            return new Response<>(false, "Name cannot be empty", null);
        if (email == null || email.isBlank())
            return new Response<>(false, "Email cannot be empty", null);
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$"))
            return new Response<>(false, "Email format is invalid", null);
        if (phone == null || phone.isBlank())
            return new Response<>(false, "Phone cannot be empty", null);
        if (!phone.matches("^\\+?\\d{10,13}$"))
            return new Response<>(false, "Phone number is invalid", null);
        if (specialization == null || specialization.isBlank())
            return new Response<>(false, "Specialization cannot be empty", null);
        // TODO: doctorService.validateAndUpdate(doctorId, name, email, phone, specialization)
        return new Response<>(true, "Changes submitted for verification", null);
    }
}