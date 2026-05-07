package com.pulsehms.patient.service;

import com.pulsehms.shared.model.*;
import com.pulsehms.shared.repository.interfaces.*;
import com.pulsehms.shared.repository.repositories.*;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.time.LocalDate;
import java.util.List;

public class PatientService {

    private final IPatientRepository patientRepository;
    private final IDoctorRepository doctorRepository;
    private final IAppointmentRepository appointmentRepository;
    private final IDoctorSlotRepository doctorSlotRepository;

    public PatientService(IPatientRepository patientRepository,
                          IDoctorRepository doctorRepository,
                          IAppointmentRepository appointmentRepository,
                          IDoctorSlotRepository doctorSlotRepository) {
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
        this.doctorSlotRepository = doctorSlotRepository;
    }

    public Response<Void> registerPatient(
            String firstname, String lastname, String username, String cnic, String email, String phone,
            String gender, String dob, String bloodGroup,
            String address, String city,
            String emergencyName, String emergencyPhone,
            double height, double weight,
            String allergies, String diseases, String medications,
            String password) {

        String hash;
        try {
        } catch (Exception e) {
            e.printStackTrace();
            return new Response<>(false, "Internal system failure.", null);
        }
        hash = password;

        Patient patient = new Patient();
        patient.setFirstName(firstname);
        patient.setLastName(lastname);
        patient.setCnic(cnic);
        patient.setEmail(email);
        patient.setPhoneNumber(phone);
        patient.setGender(gender);
        patient.setPasswordHash(hash);
        patient.setUsername(username);

        // Parse dob string back to LocalDate
        try {
            patient.setDob(LocalDate.parse(dob));
        } catch (Exception e) {
            return new Response<>(false, "Invalid date of birth format.", null);
        }

        patient.setBloodGroup(bloodGroup);
        patient.setAddress(address);
        patient.setCity(city);
        patient.setEmergencyName(emergencyName);
        patient.setEmergencyPhone(emergencyPhone);
        patient.setHeightCm(height);
        patient.setWeightKg(weight);
        patient.setAllergies(allergies);
        patient.setDiseases(diseases);
        patient.setMedications(medications);

        Response<Void> repoResponse = patientRepository.addPatient(patient);

        if (!repoResponse.success())
            return new Response<>(false, repoResponse.message(), null);

        return new Response<>(true, "Patient registered successfully.", repoResponse.data());
    }
    public Response<List<Doctor>> searchDoctors(String speciality, String name) {
        return doctorRepository.searchDoctors(speciality, name);
    }
    public Response<List<String>> getSpecialities() {
        return doctorRepository.getSpecialities();
    }
    public Response<List<DoctorSlot>> getAvailableSlots(int doctorID, String date) {
        return doctorSlotRepository.getAvailableSlots(doctorID, date);
    }
    public Response<Void> bookAppointment(int doctorID, int slotID) {
        int userID = Session.getCurrentUser().getUserID();
        return appointmentRepository.bookAppointment(doctorID, slotID,userID);
    }

    public Response<Void> bookAppointment(int doctorID, int slotID, int patientID, int bookedByUserID) {
        return appointmentRepository.bookAppointment(doctorID, slotID, patientID, bookedByUserID);
    }
    public Response<Void> cancelAppointment(int appointmentID) {
        return appointmentRepository.cancelAppointment(appointmentID);
    }
    public Response<List<Appointment>> getMyAppointments() {
        int userID = Session.getCurrentUser().getUserID();
        return appointmentRepository.getMyAppointments(userID);
    }
    public Response<Patient> findPatientByCNIC(String cnic) {
        return patientRepository.findPatientByCNIC(cnic);
    }
}