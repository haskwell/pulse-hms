package com.pulsehms.patient.service;

import com.pulsehms.patient.repository.PatientRepository;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.model.Appointment;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.DoctorSlot;
import javafx.collections.ObservableList;
import java.time.LocalDate;

public class PatientService {

    PatientRepository patientRepository = new PatientRepository();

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
    public Response<ObservableList<Doctor>> searchDoctors(String speciality, String name) {
        return patientRepository.searchDoctors(speciality, name);
    }
    public Response<ObservableList<String>> getSpecialities() {
        return patientRepository.getSpecialities();
    }
    public Response<ObservableList<DoctorSlot>> getAvailableSlots(int doctorID, String date) {
        return patientRepository.getAvailableSlots(doctorID, date);
    }
    public Response<Void> bookAppointment(int doctorID, int slotID) {
        return patientRepository.bookAppointment(doctorID, slotID);
    }
    public Response<Void> cancelAppointment(int appointmentID) {
        return patientRepository.cancelAppointment(appointmentID);
    }
    public Response<ObservableList<Appointment>> getMyAppointments() {
        return patientRepository.getMyAppointments();
    }
}