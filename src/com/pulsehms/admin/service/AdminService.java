package com.pulsehms.admin.service;

import com.pulsehms.shared.model.*;
import com.pulsehms.shared.repository.interfaces.*;
import com.pulsehms.shared.repository.repositories.*;
import com.pulsehms.shared.util.PasswordUtils;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

import java.time.LocalDate;
import java.util.List;

public class AdminService {

    private final IAdminRepository adminRepository;
    private final INurseRepository nurseRepository;
    private final IStaffRepository staffRepository;
    private final IDoctorRepository doctorRepository;
    private final IVerificationRequestRepository verificationRequestRepository;
    private final IPatientRepository patientRepository;

    public AdminService(IAdminRepository adminRepository,
                        INurseRepository nurseRepository,
                        IStaffRepository staffRepository,
                        IDoctorRepository doctorRepository,
                        IVerificationRequestRepository verificationRequestRepository,
                        IPatientRepository patientRepository) {
        this.adminRepository = adminRepository;
        this.nurseRepository = nurseRepository;
        this.staffRepository = staffRepository;
        this.doctorRepository = doctorRepository;
        this.verificationRequestRepository = verificationRequestRepository;
        this.patientRepository = patientRepository;
    }

    public Response<Void> approveRequest(int requestID, int doctorID) {
        int adminID = Session.getCurrentUser().getUserID();
        Response<Void> res = verificationRequestRepository.approveRequest(requestID, adminID, doctorID);
        if (res.success()) {
            VerificationRequest vr = verificationRequestRepository.getRequestByID(requestID).data();
            Doctor doctor = doctorRepository.getDoctorByID(doctorID).data();

            doctor.setSpecialization(vr.getSpecialization());
            doctor.setAboutMe(vr.getAboutMe());
            doctor.setQualification(vr.getQualification());
            doctor.setConsultationFee(vr.getConsultationFee());

            Response<Doctor> updateRes = doctorRepository.updateDoctor(doctor);
            if (!updateRes.success()) {
                return new Response<>(false, "Approved but failed to update doctor: " + updateRes.message(), null);
            }
            return new Response<>(true, "Approved and updated", null);
        } else {
            return new Response<>(false, "Request approval failed", null);
        }
    }

    public Response<List<Doctor>> getAllDoctors() {
        Response<List<Doctor>> res = doctorRepository.getAllDoctors();
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Doctor fetching failed", null);
        }
    }

    public Response<List<Nurse>> getAllNurses() {
        Response<List<Nurse>> res = nurseRepository.getAllNurses();
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Nurse fetching failed", null);
        }
    }

    public Response<List<Staff>> getAllStaff() {
        Response<List<Staff>> res = staffRepository.getAllStaff();
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Staff fetching failed", null);
        }
    }

    public Response<List<Patient>> getAllPatients() {
        Response<List<Patient>> res = patientRepository.getAllPatients();
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Patient fetching failed", null);
        }
    }

    public Response<List<Doctor>> searchDoctors(String query) {
        Response<List<Doctor>> res = doctorRepository.searchDoctors(query);
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Doctor search failed", null);
        }
    }

    public Response<List<Nurse>> searchNurses(String query) {
        Response<List<Nurse>> res = nurseRepository.searchNurses(query);
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Nurse search failed", null);
        }
    }

    public Response<List<Staff>> searchStaff(String query) {
        Response<List<Staff>> res = staffRepository.searchStaff(query);
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Staff search failed", null);
        }
    }

    public Response<List<Patient>> searchPatients(String query) {
        Response<List<Patient>> res = patientRepository.searchPatients(query);
        if(res.success()){
            return res;
        }
        else{
            return new Response<>(false, "Patient search failed", null);
        }
    }

    public Response<Doctor> addDoctor(String username, String firstName, String lastName, String cnic, String email,
                                     String phoneNumber, String gender, String password,
                                     boolean isActive, String departmentId, String specialization,
                                     String qualification, String aboutMe, String consultationFee) {
        try {
            // Validate username
            if (username == null || username.trim().isEmpty()) {
                return new Response<>(false, "Username is required", null);
            }
            if (!username.matches("^[a-zA-Z0-9_]{3,50}$")) {
                return new Response<>(false, "Username must be 3-50 characters (letters, numbers, underscores only)", null);
            }

            // Create Doctor object
            Doctor doctor = new Doctor();
            doctor.setUsername(username.trim());
            doctor.setFirstName(firstName);
            doctor.setLastName(lastName);
            doctor.setCnic(cnic);
            doctor.setEmail(email);
            doctor.setPhoneNumber(phoneNumber);
            doctor.setPasswordHash(PasswordUtils.hash(password));
            doctor.setGender(gender);
            doctor.setRole("Doctor");
            doctor.setActive(isActive);
            doctor.setDepartmentID(Integer.parseInt(departmentId));
            doctor.setSpecialization(specialization);
            doctor.setQualification(qualification);
            doctor.setAboutMe(aboutMe != null ? aboutMe : "");
            doctor.setConsultationFee(Double.parseDouble(consultationFee));
            doctor.setRating(0.0); // Default rating

            Response<Doctor> res = doctorRepository.addDoctor(doctor);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to add doctor: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error creating doctor: " + e.getMessage(), null);
        }
    }

    public Response<Nurse> addNurse(String username, String firstName, String lastName, String cnic, String email,
                                   String phoneNumber, String gender, String password,
                                   boolean isActive, String departmentId, String shift) {
        try {
            // Validate username
            if (username == null || username.trim().isEmpty()) {
                return new Response<>(false, "Username is required", null);
            }
            if (!username.matches("^[a-zA-Z0-9_]{3,50}$")) {
                return new Response<>(false, "Username must be 3-50 characters (letters, numbers, underscores only)", null);
            }

            // Create Nurse object
            Nurse nurse = new Nurse();
            nurse.setUsername(username.trim());
            nurse.setFirstName(firstName);
            nurse.setLastName(lastName);
            nurse.setCnic(cnic);
            nurse.setEmail(email);
            nurse.setPhoneNumber(phoneNumber);
            nurse.setPasswordHash(PasswordUtils.hash(password));
            nurse.setGender(gender);
            nurse.setRole("Nurse");
            nurse.setActive(isActive);
            nurse.setDepartmentID(Integer.parseInt(departmentId));
            nurse.setShift(shift);

            Response<Nurse> res = nurseRepository.addNurse(nurse);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to add nurse: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error creating nurse: " + e.getMessage(), null);
        }
    }

    public Response<Staff> addStaff(String username, String firstName, String lastName, String cnic, String email,
                                   String phoneNumber, String gender, String password,
                                   boolean isActive, String departmentId, String shift) {
        try {
            // Validate username
            if (username == null || username.trim().isEmpty()) {
                return new Response<>(false, "Username is required", null);
            }
            if (!username.matches("^[a-zA-Z0-9_]{3,50}$")) {
                return new Response<>(false, "Username must be 3-50 characters (letters, numbers, underscores only)", null);
            }

            // Create Staff object
            Staff staff = new Staff();
            staff.setUsername(username.trim());
            staff.setFirstName(firstName);
            staff.setLastName(lastName);
            staff.setCnic(cnic);
            staff.setEmail(email);
            staff.setPhoneNumber(phoneNumber);
            staff.setPasswordHash(PasswordUtils.hash(password));
            staff.setGender(gender);
            staff.setRole("Staff");
            staff.setActive(isActive);
            staff.setDepartmentID(Integer.parseInt(departmentId));
            staff.setShift(shift);

            Response<Staff> res = staffRepository.addStaff(staff);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to add staff: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error creating staff: " + e.getMessage(), null);
        }
    }

    public Response<Void> addPatient(String username, String firstName, String lastName, String cnic, String email,
                                       String phoneNumber, String gender, String password,
                                       boolean isActive, LocalDate dob, String bloodGroup,
                                       String address, String city, String emergencyName,
                                       String emergencyPhone, String heightCm, String weightKg,
                                       String allergies, String diseases, String medications) {
        try {
            // Validate username
            if (username == null || username.trim().isEmpty()) {
                return new Response<>(false, "Username is required", null);
            }
            if (!username.matches("^[a-zA-Z0-9_]{3,50}$")) {
                return new Response<>(false, "Username must be 3-50 characters (letters, numbers, underscores only)", null);
            }

            // Create Patient object
            Patient patient = new Patient();
            patient.setUsername(username.trim());
            patient.setFirstName(firstName);
            patient.setLastName(lastName);
            patient.setCnic(cnic);
            patient.setEmail(email);
            patient.setPhoneNumber(phoneNumber);
            patient.setPasswordHash(PasswordUtils.hash(password));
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

            Response<Void> res = patientRepository.addPatient(patient);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to add patient: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error creating patient: " + e.getMessage(), null);
        }
    }

    public Response<Doctor> updateDoctor(String username, String firstName, String lastName, String cnic, String email,
                                       String phoneNumber, String gender, String password,
                                       boolean isActive, String departmentId, String specialization,
                                       String qualification, String aboutMe, String consultationFee) {
        try {
            // Create Doctor object for update
            Doctor doctor = new Doctor();
            doctor.setUsername(username);
            doctor.setFirstName(firstName);
            doctor.setLastName(lastName);
            doctor.setCnic(cnic);
            doctor.setEmail(email);
            doctor.setPhoneNumber(phoneNumber);
            doctor.setGender(gender);
            doctor.setActive(isActive);
            doctor.setDepartmentID(Integer.parseInt(departmentId));
            doctor.setSpecialization(specialization);
            doctor.setQualification(qualification);
            doctor.setAboutMe(aboutMe != null ? aboutMe : "");
            doctor.setConsultationFee(Double.parseDouble(consultationFee));

            Response<Doctor> res = doctorRepository.updateDoctor(doctor);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to update doctor: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error updating doctor: " + e.getMessage(), null);
        }
    }

    public Response<Nurse> updateNurse(String username, String firstName, String lastName, String cnic, String email,
                                     String phoneNumber, String gender, String password,
                                     boolean isActive, String departmentId, String shift) {
        try {
            // Create Nurse object for update
            Nurse nurse = new Nurse();
            nurse.setUsername(username);
            nurse.setFirstName(firstName);
            nurse.setLastName(lastName);
            nurse.setCnic(cnic);
            nurse.setEmail(email);
            nurse.setPhoneNumber(phoneNumber);
            nurse.setGender(gender);
            nurse.setActive(isActive);
            nurse.setDepartmentID(Integer.parseInt(departmentId));
            nurse.setShift(shift);

            Response<Nurse> res = nurseRepository.updateNurse(nurse);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to update nurse: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error updating nurse: " + e.getMessage(), null);
        }
    }

    public Response<Staff> updateStaff(String username, String firstName, String lastName, String cnic, String email,
                                       String phoneNumber, String gender, String password,
                                       boolean isActive, String departmentId, String shift) {
        try {
            // Create Staff object for update
            Staff staff = new Staff();
            staff.setUsername(username);
            staff.setFirstName(firstName);
            staff.setLastName(lastName);
            staff.setCnic(cnic);
            staff.setEmail(email);
            staff.setPhoneNumber(phoneNumber);
            staff.setGender(gender);
            staff.setActive(isActive);
            staff.setDepartmentID(Integer.parseInt(departmentId));
            staff.setShift(shift);

            Response<Staff> res = staffRepository.updateStaff(staff);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to update staff: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error updating staff: " + e.getMessage(), null);
        }
    }

    public Response<Void> updatePatient(String username, String firstName, String lastName, String cnic, String email,
                                          String phoneNumber, String gender, String password,
                                          boolean isActive, LocalDate dob, String bloodGroup,
                                          String address, String city, String emergencyName,
                                          String emergencyPhone, String heightCm, String weightKg,
                                          String allergies, String diseases, String medications) {
        try {
            // Create Patient object for update
            Patient patient = new Patient();
            patient.setUsername(username);
            patient.setFirstName(firstName);
            patient.setLastName(lastName);
            patient.setCnic(cnic);
            patient.setEmail(email);
            patient.setPhoneNumber(phoneNumber);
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

            Response<Void> res = patientRepository.updatePatient(patient);
            if (res.success()) {
                return res;
            } else {
                return new Response<>(false, "Failed to update patient: " + res.message(), null);
            }
        } catch (Exception e) {
            return new Response<>(false, "Error updating patient: " + e.getMessage(), null);
        }
    }

    public Response<List<Integer>> getUserCount() {
        Response<List<Integer>> res = adminRepository.getUserCount();
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, "Failed to retrieve user counts: " + res.message(), null);
        }
    }

    public Response<List<VerificationRequest>> getAllRequests() {
        Response<List<VerificationRequest>> res = verificationRequestRepository.getAllRequests();
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, "Failed to retrieve verification requests: " + res.message(), null);
        }

    }

    public Response<List<VerificationRequest>> searchRequests(String query) {
        Response<List<VerificationRequest>> res = verificationRequestRepository.searchRequests(query);
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, "Failed to search verification requests: " + res.message(), null);
        }
    }

    public Response<Void> rejectRequest(int requestID, String reason) {
        int adminID = Session.getCurrentUser().getUserID();
        Response<Void> res = verificationRequestRepository.rejectRequest(requestID, adminID, reason);
        if (res.success()) {
            return new Response<>(true, "Request rejected successfully", null);
        } else {
            return new Response<>(false, "Failed to reject request: " + res.message(), null);
        }
    }
}