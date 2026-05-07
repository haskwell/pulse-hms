package com.pulsehms.admin.controller;

import com.pulsehms.admin.service.AdminService;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;

import java.time.LocalDate;
import java.util.List;

public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    public Response<Void> approveRequest(int requestID, int doctorID) {

        Response<Void> res = adminService.approveRequest(requestID, doctorID);
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }

    }

    public Response<List<Doctor>> getAllDoctors() {
        Response<List<Doctor>> res = adminService.getAllDoctors();
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<Nurse>> getAllNurses() {
        Response<List<Nurse>> res = adminService.getAllNurses();
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<Staff>> getAllStaff() {
        Response<List<Staff>> res = adminService.getAllStaff();
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<Patient>> getAllPatients() {
        Response<List<Patient>> res = adminService.getAllPatients();
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<Doctor>> searchDoctors(String query) {
        Response<List<Doctor>> res = adminService.searchDoctors(query);
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<Nurse>> searchNurses(String query) {
        Response<List<Nurse>> res = adminService.searchNurses(query);
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<Staff>> searchStaff(String query) {
        Response<List<Staff>> res = adminService.searchStaff(query);
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<Patient>> searchPatients(String query) {
        Response<List<Patient>> res = adminService.searchPatients(query);
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<Doctor> addDoctor(String operation, String username, String firstName, String lastName, String cnic, String email,
                                     String phoneNumber, String gender, String password,
                                     boolean isActive, String departmentId, String specialization,
                                     String qualification, String aboutMe, String consultationFee) {
        if (operation == null || (!operation.equals("add") && !operation.equals("update"))) {
            return new Response<>(false, "Operation must be 'add' or 'update'", null);
        }
        
        // Input validation
        if (username == null || username.trim().isEmpty()) {
            return new Response<>(false, "Username is required", null);
        }
        if (!username.matches("^[a-zA-Z0-9_]{3,50}$")) {
            return new Response<>(false, "Username must be 3-50 characters (letters, numbers, underscores only)", null);
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            return new Response<>(false, "First name is required", null);
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            return new Response<>(false, "Last name is required", null);
        }
        if (cnic == null || !cnic.matches("\\d{5}-\\d{7}-\\d{1}")) {
            return new Response<>(false, "CNIC must be in format XXXXX-XXXXXXX-X", null);
        }
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return new Response<>(false, "Invalid email format", null);
        }
        if (phoneNumber == null || !phoneNumber.matches("\\d{4}-\\d{7}")) {
            return new Response<>(false, "Phone number must be in format XXXX-XXXXXXX", null);
        }
        if (gender == null || (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other"))) {
            return new Response<>(false, "Gender must be Male, Female, or Other", null);
        }
        if (departmentId == null || departmentId.trim().isEmpty()) {
            return new Response<>(false, "Department ID is required", null);
        }
        if (specialization == null || specialization.trim().isEmpty()) {
            return new Response<>(false, "Specialization is required", null);
        }
        if (qualification == null || qualification.trim().isEmpty()) {
            return new Response<>(false, "Qualification is required", null);
        }
        if (consultationFee == null || consultationFee.trim().isEmpty()) {
            return new Response<>(false, "Consultation fee is required", null);
        }

        if (operation.equals("add") && (password == null || password.length() < 6)) {
            return new Response<>(false, "Password must be at least 6 characters", null);
        }

        try {
            Integer.parseInt(departmentId);
            Double.parseDouble(consultationFee);
        } catch (NumberFormatException e) {
            return new Response<>(false, "Department ID and consultation fee must be valid numbers", null);
        }

        Response<Doctor> res;
        if (operation.equals("add")) {
            res = adminService.addDoctor(username, firstName, lastName, cnic, email, phoneNumber,
                                       gender, password, isActive, departmentId,
                                       specialization, qualification, aboutMe, consultationFee);
        } else {
            res = adminService.updateDoctor(username, firstName, lastName, cnic, email, phoneNumber,
                                          gender, password, isActive, departmentId,
                                          specialization, qualification, aboutMe, consultationFee);
        }
        
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }
    public Response<Nurse> addNurse(String operation, String username, String firstName, String lastName, String cnic, String email,
                                   String phoneNumber, String gender, String password,
                                   boolean isActive, String departmentId, String shift) {
        if (operation == null || (!operation.equals("add") && !operation.equals("update"))) {
            return new Response<>(false, "Operation must be 'add' or 'update'", null);
        }
        
        // Input validation
        if (username == null || username.trim().isEmpty()) {
            return new Response<>(false, "Username is required", null);
        }
        if (!username.matches("^[a-zA-Z0-9_]{3,50}$")) {
            return new Response<>(false, "Username must be 3-50 characters (letters, numbers, underscores only)", null);
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            return new Response<>(false, "First name is required", null);
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            return new Response<>(false, "Last name is required", null);
        }
        if (cnic == null || !cnic.matches("\\d{5}-\\d{7}-\\d{1}")) {
            return new Response<>(false, "CNIC must be in format XXXXX-XXXXXXX-X", null);
        }
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return new Response<>(false, "Invalid email format", null);
        }
        if (phoneNumber == null || !phoneNumber.matches("\\d{4}-\\d{7}")) {
            return new Response<>(false, "Phone number must be in format XXXX-XXXXXXX", null);
        }
        if (gender == null || (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other"))) {
            return new Response<>(false, "Gender must be Male, Female, or Other", null);
        }
        if (operation.equals("add") && (password == null || password.length() < 6)) {
            return new Response<>(false, "Password must be at least 6 characters", null);
        }
        if (departmentId == null || departmentId.trim().isEmpty()) {
            return new Response<>(false, "Department ID is required", null);
        }
        if (shift == null || shift.trim().isEmpty()) {
            return new Response<>(false, "Shift is required", null);
        }

        try {
            Integer.parseInt(departmentId);
        } catch (NumberFormatException e) {
            return new Response<>(false, "Department ID must be a valid number", null);
        }

        Response<Nurse> res;
        if (operation.equals("add")) {
            res = adminService.addNurse(username, firstName, lastName, cnic, email, phoneNumber,
                                     gender, password, isActive, departmentId, shift);
        } else {
            res = adminService.updateNurse(username, firstName, lastName, cnic, email, phoneNumber,
                                        gender, password, isActive, departmentId, shift);
        }
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }
    public Response<Staff> addStaff(String operation, String username, String firstName, String lastName, String cnic, String email,
                                   String phoneNumber, String gender, String password,
                                   boolean isActive, String departmentId, String shift) {
        if (operation == null || (!operation.equals("add") && !operation.equals("update"))) {
            return new Response<>(false, "Operation must be 'add' or 'update'", null);
        }
        
        // Input validation
        if (username == null || username.trim().isEmpty()) {
            return new Response<>(false, "Username is required", null);
        }
        if (!username.matches("^[a-zA-Z0-9_]{3,50}$")) {
            return new Response<>(false, "Username must be 3-50 characters (letters, numbers, underscores only)", null);
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            return new Response<>(false, "First name is required", null);
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            return new Response<>(false, "Last name is required", null);
        }
        if (cnic == null || !cnic.matches("\\d{5}-\\d{7}-\\d{1}")) {
            return new Response<>(false, "CNIC must be in format XXXXX-XXXXXXX-X", null);
        }
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return new Response<>(false, "Invalid email format", null);
        }
        if (phoneNumber == null || !phoneNumber.matches("\\d{4}-\\d{7}")) {
            return new Response<>(false, "Phone number must be in format XXXX-XXXXXXX", null);
        }
        if (gender == null || (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other"))) {
            return new Response<>(false, "Gender must be Male, Female, or Other", null);
        }
        if (operation.equals("add") && password == null || password.length() < 6) {
            return new Response<>(false, "Password must be at least 6 characters", null);
        }
        if (departmentId == null || departmentId.trim().isEmpty()) {
            return new Response<>(false, "Department ID is required", null);
        }
        if (shift == null || shift.trim().isEmpty()) {
            return new Response<>(false, "Shift is required", null);
        }

        try {
            Integer.parseInt(departmentId);
        } catch (NumberFormatException e) {
            return new Response<>(false, "Department ID must be a valid number", null);
        }

        Response<Staff> res;
        if (operation.equals("add")) {
            res = adminService.addStaff(username, firstName, lastName, cnic, email, phoneNumber,
                                     gender, password, isActive, departmentId, shift);
        } else {
            res = adminService.updateStaff(username, firstName, lastName, cnic, email, phoneNumber,
                                        gender, password, isActive, departmentId, shift);
        }
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }
    public Response<Void> addPatient(String operation, String username, String firstName, String lastName, String cnic, String email,
                                       String phoneNumber, String gender, String password,
                                       boolean isActive, LocalDate dob, String bloodGroup,
                                       String address, String city, String emergencyName,
                                       String emergencyPhone, String heightCm, String weightKg,
                                       String allergies, String diseases, String medications) {
        if (operation == null || (!operation.equals("add") && !operation.equals("update"))) {
            return new Response<>(false, "Operation must be 'add' or 'update'", null);
        }
        
        // Input validation
        if (username == null || username.trim().isEmpty()) {
            return new Response<>(false, "Username is required", null);
        }
        if (!username.matches("^[a-zA-Z0-9_]{3,50}$")) {
            return new Response<>(false, "Username must be 3-50 characters (letters, numbers, underscores only)", null);
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            return new Response<>(false, "First name is required", null);
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            return new Response<>(false, "Last name is required", null);
        }
        if (cnic == null || !cnic.matches("\\d{5}-\\d{7}-\\d{1}")) {
            return new Response<>(false, "CNIC must be in format XXXXX-XXXXXXX-X", null);
        }
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return new Response<>(false, "Invalid email format", null);
        }
        if (phoneNumber == null || !phoneNumber.matches("\\d{4}-\\d{7}")) {
            return new Response<>(false, "Phone number must be in format XXXX-XXXXXXX", null);
        }
        if (gender == null || (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other"))) {
            return new Response<>(false, "Gender must be Male, Female, or Other", null);
        }
        if (operation.equals("add") && (password == null || password.length() < 6)) {
            return new Response<>(false, "Password must be at least 6 characters", null);
        }
        if (dob == null) {
            return new Response<>(false, "Date of birth is required", null);
        }
        if (bloodGroup == null || bloodGroup.trim().isEmpty()) {
            return new Response<>(false, "Blood group is required", null);
        }
        if (address == null || address.trim().isEmpty()) {
            return new Response<>(false, "Address is required", null);
        }
        if (city == null || city.trim().isEmpty()) {
            return new Response<>(false, "City is required", null);
        }
        if (emergencyName == null || emergencyName.trim().isEmpty()) {
            return new Response<>(false, "Emergency contact name is required", null);
        }
        if (emergencyPhone == null || !emergencyPhone.matches("\\d{4}-\\d{7}")) {
            return new Response<>(false, "Emergency phone must be in format XXXX-XXXXXXX", null);
        }
        if (heightCm == null || heightCm.trim().isEmpty()) {
            return new Response<>(false, "Height is required", null);
        }
        if (weightKg == null || weightKg.trim().isEmpty()) {
            return new Response<>(false, "Weight is required", null);
        }

        try {
            Double.parseDouble(heightCm);
            Double.parseDouble(weightKg);
        } catch (NumberFormatException e) {
            return new Response<>(false, "Height and weight must be valid numbers", null);
        }

        Response<Void> res;
        if (operation.equals("add")) {
            res = adminService.addPatient(username, firstName, lastName, cnic, email, phoneNumber,
                                         gender, password, isActive, dob, bloodGroup,
                                         address, city, emergencyName, emergencyPhone,
                                         heightCm, weightKg, allergies, diseases, medications);
        } else {
            res = adminService.updatePatient(username, firstName, lastName, cnic, email, phoneNumber,
                                            gender, password, isActive, dob, bloodGroup,
                                            address, city, emergencyName, emergencyPhone,
                                            heightCm, weightKg, allergies, diseases, medications);
        }
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<Integer>> getUserCount() {
        Response<List<Integer>> res = adminService.getUserCount();
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<VerificationRequest>> getAllRequests() {
        Response<List<VerificationRequest>> res = adminService.getAllRequests();
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }

    public Response<List<VerificationRequest>> searchRequests(String query) {

        Response<List<VerificationRequest>> res = adminService.searchRequests(query);
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }

    }

    public Response<Void> rejectRequest(int requestID, String reason) {
        Response<Void> res = adminService.rejectRequest(requestID, reason);
        if (res.success()) {
            return res;
        } else {
            return new Response<>(false, res.message(), null);
        }
    }
}