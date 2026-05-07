package com.pulsehms.patient.controller;

import com.pulsehms.patient.service.PatientService;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;

import java.time.LocalDate;
import java.util.List;

public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    public Response<Void> registerPatient(
            String firstname, String lastname, String username, String cnic, String email, String phone,
            String gender, String dob, String bloodGroup,
            String address, String city,
            String emergencyName, String emergencyPhone,
            double height, double weight,
            String allergies, String diseases, String medications,
            String password, String confirmPassword) {

        // ── First Name ──
        if (firstname == null || firstname.trim().isEmpty())
            return new Response<>(false, "First name is required.", null);
        if (!firstname.trim().matches("[a-zA-Z ]{2,50}"))
            return new Response<>(false, "First name must be 2-50 letters only.", null);

        // ── Last Name ──
        if (lastname == null || lastname.trim().isEmpty())
            return new Response<>(false, "Last name is required.", null);
        if (!lastname.trim().matches("[a-zA-Z ]{2,50}"))
            return new Response<>(false, "Last name must be 2-50 letters only.", null);

        // ── Username ──
        if (username == null || username.trim().isEmpty())
            return new Response<>(false, "Username is required.", null);
        if (!username.trim().matches("[a-zA-Z0-9_]{3,50}"))
            return new Response<>(false, "Username must be 3-50 characters (letters, numbers, underscores only).", null);

        // ── CNIC — must match XXXXX-XXXXXXX-X ──
        if (cnic == null || cnic.trim().isEmpty())
            return new Response<>(false, "CNIC is required.", null);
        if (!cnic.trim().matches("^[0-9]{5}-[0-9]{7}-[0-9]{1}$"))
            return new Response<>(false, "CNIC must be in format XXXXX-XXXXXXX-X (e.g. 35201-1234567-1).", null);

        // ── Email ──
        if (email == null || email.trim().isEmpty())
            return new Response<>(false, "Email is required.", null);
        if (!email.trim().matches("^[\\w.+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$"))
            return new Response<>(false, "Invalid email address format.", null);
        if (email.trim().length() > 100)
            return new Response<>(false, "Email must not exceed 100 characters.", null);

        // ── Phone — must match DB check: ^[0-9\+\-]{7,15}$ ──
        if (phone == null || phone.trim().isEmpty())
            return new Response<>(false, "Phone number is required.", null);
        if (!phone.trim().matches("^[0-9+\\-]{7,15}$"))
            return new Response<>(false, "Phone must be 7-15 characters (digits, +, - only).", null);

        // ── Gender ──
        if (gender == null || gender.trim().isEmpty())
            return new Response<>(false, "Gender is required.", null);
        if (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other"))
            return new Response<>(false, "Gender must be Male, Female, or Other.", null);

        // ── Date of Birth ──
        if (dob == null || dob.trim().isEmpty())
            return new Response<>(false, "Date of birth is required.", null);
        try {
            java.time.LocalDate dobDate = java.time.LocalDate.parse(dob);
            if (dobDate.isAfter(java.time.LocalDate.now()))
                return new Response<>(false, "Date of birth cannot be in the future.", null);
            if (dobDate.isBefore(java.time.LocalDate.of(1900, 1, 1)))
                return new Response<>(false, "Date of birth is not valid.", null);
        } catch (Exception e) {
            return new Response<>(false, "Invalid date of birth format.", null);
        }

        // ── Blood Group (optional but must be valid if provided) ──
        if (bloodGroup != null && !bloodGroup.trim().isEmpty()) {
            if (!bloodGroup.matches("^(A|B|AB|O)[+-]$"))
                return new Response<>(false, "Blood group must be one of: A+, A-, B+, B-, AB+, AB-, O+, O-.", null);
        }

        // ── Emergency Contact Name ──
        if (emergencyName == null || emergencyName.trim().isEmpty())
            return new Response<>(false, "Emergency contact name is required.", null);
        if (emergencyName.trim().length() > 100)
            return new Response<>(false, "Emergency contact name must not exceed 100 characters.", null);

        // ── Emergency Phone — must match DB check: ^[0-9\+\-]{7,15}$ ──
        if (emergencyPhone == null || emergencyPhone.trim().isEmpty())
            return new Response<>(false, "Emergency contact phone is required.", null);
        if (!emergencyPhone.trim().matches("^[0-9+\\-]{7,15}$"))
            return new Response<>(false, "Emergency phone must be 7-15 characters (digits, +, - only).", null);

        // ── Height (optional but must be positive if provided) ──
        if (height < 0 || height > 300)
            return new Response<>(false, "Height must be between 0 and 300 cm.", null);

        // ── Weight (optional but must be positive if provided) ──
        if (weight < 0 || weight > 700)
            return new Response<>(false, "Weight must be between 0 and 700 kg.", null);

        // ── Password ──
        if (password == null || password.length() < 8)
            return new Response<>(false, "Password must be at least 8 characters long.", null);
        if (password.length() > 255)
            return new Response<>(false, "Password is too long.", null);

        // ── Password Confirmation ──
        if (confirmPassword == null || confirmPassword.isEmpty())
            return new Response<>(false, "Password confirmation is required.", null);
        if (!password.equals(confirmPassword))
            return new Response<>(false, "Passwords do not match.", null);

        Response<Void> serviceResponse = patientService.registerPatient(
                firstname, lastname, username, cnic, email, phone,
                gender, dob, bloodGroup,
                address, city,
                emergencyName, emergencyPhone,
                height, weight,
                allergies, diseases, medications,
                password
        );

        if (!serviceResponse.success())
            return new Response<>(false, serviceResponse.message(), null);

        return new Response<>(true, "Patient registered successfully.", null);
    }
    public Response<List<Doctor>> searchDoctors(String speciality, String name) {
        return patientService.searchDoctors(speciality, name);
    }

    public Response<List<DoctorSlot>> getAvailableSlots(int doctorID, String date) {
        return patientService.getAvailableSlots(doctorID, date);
    }
    public Response<List<String>> getSpecialities() {
        return patientService.getSpecialities();
    }

    public Response<Void> bookAppointment(int doctorID, int slotID) {
        return patientService.bookAppointment(doctorID, slotID);
    }

    public Response<Void> bookAppointment(int doctorID, int slotID, int patientID, int bookedByUserID) {
        return patientService.bookAppointment(doctorID, slotID, patientID, bookedByUserID);
    }

    public Response<Void> cancelAppointment(int appointmentID) {
        return patientService.cancelAppointment(appointmentID);
    }

    public Response<List<Appointment>> getMyAppointments() {
        return patientService.getMyAppointments();
    }

    public Response<Patient> findPatientByCNIC(String cnic) {
        if (cnic == null || cnic.trim().isEmpty()) {
            return new Response<>(false, "CNIC is required.", null);
        }
        if (!cnic.trim().matches("^[0-9]{5}-[0-9]{7}-[0-9]{1}$")) {
            return new Response<>(false, "CNIC must be in format XXXXX-XXXXXXX-X.", null);
        }
        return patientService.findPatientByCNIC(cnic);
    }
}