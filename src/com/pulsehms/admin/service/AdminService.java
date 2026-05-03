package com.pulsehms.admin.service;

import com.pulsehms.admin.repository.AdminRepository;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.Nurse;
import com.pulsehms.shared.model.Staff;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.util.Response;

import java.time.LocalDate;
import java.util.List;

public class AdminService {

    private final AdminRepository adminRepository = new AdminRepository();

    public Response<List<Doctor>> getAllDoctors() {
        Response<List<Doctor>> res = adminRepository.getAllDoctors();
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Doctor fetching failed", null);
        }
    }

    public Response<List<Nurse>> getAllNurses() {
        Response<List<Nurse>> res = adminRepository.getAllNurses();
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Nurse fetching failed", null);
        }
    }

    public Response<List<Staff>> getAllStaff() {
        Response<List<Staff>> res = adminRepository.getAllStaff();
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Staff fetching failed", null);
        }
    }

    public Response<List<Patient>> getAllPatients() {
        Response<List<Patient>> res = adminRepository.getAllPatients();
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Patient fetching failed", null);
        }
    }

    public Response<List<Doctor>> searchDoctors(String query) {
        Response<List<Doctor>> res = adminRepository.searchDoctors(query);
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Doctor search failed", null);
        }
    }

    public Response<List<Nurse>> searchNurses(String query) {
        Response<List<Nurse>> res = adminRepository.searchNurses(query);
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Nurse search failed", null);
        }
    }

    public Response<List<Staff>> searchStaff(String query) {
        Response<List<Staff>> res = adminRepository.searchStaff(query);
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Staff search failed", null);
        }
    }

    public Response<List<Patient>> searchPatients(String query) {
        Response<List<Patient>> res = adminRepository.searchPatients(query);
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Patient search failed", null);
        }
    }

    public Response<Doctor> addDoctor(String firstName, String lastName, String cnic, String email,
                                     String phoneNumber, String gender, String password,
                                     boolean isActive, String departmentId, String specialization,
                                     String qualification, String aboutMe, String consultationFee) {
        try {
            // Generate username from first and last name
            String username = (firstName + lastName).toLowerCase().replaceAll("\\s+", "");

            // Create Doctor object
            Doctor doctor = new Doctor();
            doctor.setUsername(username);
            doctor.setFirstName(firstName);
            doctor.setLastName(lastName);
            doctor.setCnic(cnic);
            doctor.setEmail(email);
            doctor.setPhoneNumber(phoneNumber);
            doctor.setPasswordHash(password); // In real app, this should be hashed
            doctor.setGender(gender);
            doctor.setRole("Doctor");
            doctor.setActive(isActive);
            doctor.setDepartmentID(Integer.parseInt(departmentId));
            doctor.setSpecialization(specialization);
            doctor.setQualification(qualification);
            doctor.setAboutMe(aboutMe != null ? aboutMe : "");
            doctor.setConsultationFee(Double.parseDouble(consultationFee));
            doctor.setRating(0.0); // Default rating

            Response<Doctor> res = adminRepository.addDoctor(doctor);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to add doctor: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error creating doctor: " + e.getMessage(), null);
        }
    }

    public Response<Nurse> addNurse(String firstName, String lastName, String cnic, String email,
                                   String phoneNumber, String gender, String password,
                                   boolean isActive, String departmentId, String shift) {
        try {
            // Generate username from first and last name
            String username = (firstName + lastName).toLowerCase().replaceAll("\\s+", "");

            // Create Nurse object
            Nurse nurse = new Nurse();
            nurse.setUsername(username);
            nurse.setFirstName(firstName);
            nurse.setLastName(lastName);
            nurse.setCnic(cnic);
            nurse.setEmail(email);
            nurse.setPhoneNumber(phoneNumber);
            nurse.setPasswordHash(password); // In real app, this should be hashed
            nurse.setGender(gender);
            nurse.setRole("Nurse");
            nurse.setActive(isActive);
            nurse.setDepartmentID(Integer.parseInt(departmentId));
            nurse.setShift(shift);

            Response<Nurse> res = adminRepository.addNurse(nurse);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to add nurse: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error creating nurse: " + e.getMessage(), null);
        }
    }

    public Response<Staff> addStaff(String firstName, String lastName, String cnic, String email,
                                   String phoneNumber, String gender, String password,
                                   boolean isActive, String departmentId, String shift) {
        try {
            // Generate username from first and last name
            String username = (firstName + lastName).toLowerCase().replaceAll("\\s+", "");

            // Create Staff object
            Staff staff = new Staff();
            staff.setUsername(username);
            staff.setFirstName(firstName);
            staff.setLastName(lastName);
            staff.setCnic(cnic);
            staff.setEmail(email);
            staff.setPhoneNumber(phoneNumber);
            staff.setPasswordHash(password); // In real app, this should be hashed
            staff.setGender(gender);
            staff.setRole("Staff");
            staff.setActive(isActive);
            staff.setDepartmentID(Integer.parseInt(departmentId));
            staff.setShift(shift);

            Response<Staff> res = adminRepository.addStaff(staff);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to add staff: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error creating staff: " + e.getMessage(), null);
        }
    }

    public Response<Patient> addPatient(String firstName, String lastName, String cnic, String email,
                                       String phoneNumber, String gender, String password,
                                       boolean isActive, LocalDate dob, String bloodGroup,
                                       String address, String city, String emergencyName,
                                       String emergencyPhone, String heightCm, String weightKg,
                                       String allergies, String diseases, String medications) {
        try {
            // Generate username from first and last name
            String username = (firstName + lastName).toLowerCase().replaceAll("\\s+", "");

            // Create Patient object
            Patient patient = new Patient();
            patient.setUsername(username);
            patient.setFirstName(firstName);
            patient.setLastName(lastName);
            patient.setCnic(cnic);
            patient.setEmail(email);
            patient.setPhoneNumber(phoneNumber);
            patient.setPasswordHash(password); // In real app, this should be hashed
            patient.setGender(gender);
            patient.setRole("Patient");
            patient.setActive(isActive);
            patient.setDob(dob);
            patient.setBloodGroup(bloodGroup);
            patient.setAddress(address);
            patient.setCity(city);
            patient.setEmergencyName(emergencyName);
            patient.setEmergencyPhone(emergencyPhone);
            patient.setHeightCm(Double.parseDouble(heightCm));
            patient.setWeightKg(Double.parseDouble(weightKg));
            patient.setAllergies(allergies != null ? allergies : "");
            patient.setDiseases(diseases != null ? diseases : "");
            patient.setMedications(medications != null ? medications : "");

            Response<Patient> res = adminRepository.addPatient(patient);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to add patient: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error creating patient: " + e.getMessage(), null);
        }
    }

    // Update methods
    public Response<Doctor> updateDoctor(String firstName, String lastName, String cnic, String email,
                                       String phoneNumber, String gender, String password,
                                       boolean isActive, String departmentId, String specialization,
                                       String qualification, String aboutMe, String consultationFee) {
        try {
            // Create Doctor object for update
            Doctor doctor = new Doctor();
            doctor.setFirstName(firstName);
            doctor.setLastName(lastName);
            doctor.setCnic(cnic);
            doctor.setEmail(email);
            doctor.setPhoneNumber(phoneNumber);
            doctor.setPasswordHash(password);
            doctor.setGender(gender);
            doctor.setActive(isActive);
            doctor.setDepartmentID(Integer.parseInt(departmentId));
            doctor.setSpecialization(specialization);
            doctor.setQualification(qualification);
            doctor.setAboutMe(aboutMe != null ? aboutMe : "");
            doctor.setConsultationFee(Double.parseDouble(consultationFee));

            Response<Doctor> res = adminRepository.updateDoctor(doctor);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to update doctor: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error updating doctor: " + e.getMessage(), null);
        }
    }

    public Response<Nurse> updateNurse(String firstName, String lastName, String cnic, String email,
                                     String phoneNumber, String gender, String password,
                                     boolean isActive, String departmentId, String shift) {
        try {
            // Create Nurse object for update
            Nurse nurse = new Nurse();
            nurse.setFirstName(firstName);
            nurse.setLastName(lastName);
            nurse.setCnic(cnic);
            nurse.setEmail(email);
            nurse.setPhoneNumber(phoneNumber);
            nurse.setPasswordHash(password);
            nurse.setGender(gender);
            nurse.setActive(isActive);
            nurse.setDepartmentID(Integer.parseInt(departmentId));
            nurse.setShift(shift);

            Response<Nurse> res = adminRepository.updateNurse(nurse);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to update nurse: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error updating nurse: " + e.getMessage(), null);
        }
    }

    public Response<Staff> updateStaff(String firstName, String lastName, String cnic, String email,
                                       String phoneNumber, String gender, String password,
                                       boolean isActive, String departmentId, String shift) {
        try {
            // Create Staff object for update
            Staff staff = new Staff();
            staff.setFirstName(firstName);
            staff.setLastName(lastName);
            staff.setCnic(cnic);
            staff.setEmail(email);
            staff.setPhoneNumber(phoneNumber);
            staff.setPasswordHash(password);
            staff.setGender(gender);
            staff.setActive(isActive);
            staff.setDepartmentID(Integer.parseInt(departmentId));
            staff.setShift(shift);

            Response<Staff> res = adminRepository.updateStaff(staff);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to update staff: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error updating staff: " + e.getMessage(), null);
        }
    }

    public Response<Patient> updatePatient(String firstName, String lastName, String cnic, String email,
                                          String phoneNumber, String gender, String password,
                                          boolean isActive, LocalDate dob, String bloodGroup,
                                          String address, String city, String emergencyName,
                                          String emergencyPhone, String heightCm, String weightKg,
                                          String allergies, String diseases, String medications) {
        try {
            // Create Patient object for update
            Patient patient = new Patient();
            patient.setFirstName(firstName);
            patient.setLastName(lastName);
            patient.setCnic(cnic);
            patient.setEmail(email);
            patient.setPhoneNumber(phoneNumber);
            patient.setPasswordHash(password);
            patient.setGender(gender);
            patient.setActive(isActive);
            patient.setDob(dob);
            patient.setBloodGroup(bloodGroup);
            patient.setAddress(address);
            patient.setCity(city);
            patient.setEmergencyName(emergencyName);
            patient.setEmergencyPhone(emergencyPhone);
            patient.setHeightCm(Double.parseDouble(heightCm));
            patient.setWeightKg(Double.parseDouble(weightKg));
            patient.setAllergies(allergies != null ? allergies : "");
            patient.setDiseases(diseases != null ? diseases : "");
            patient.setMedications(medications != null ? medications : "");

            Response<Patient> res = adminRepository.updatePatient(patient);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to update patient: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error updating patient: " + e.getMessage(), null);
        }
    }

    // Dashboard statistics methods
    public Response<List<Integer>> getUserCount() {
        Response<List<Integer>> res = adminRepository.getUserCount();
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, "Failed to retrieve user counts: " + res.message(), null);
        }
    }
}