package com.pulsehms.controller;

import com.pulsehms.model.User;
//import com.pulsehms.service.AdminService;
import com.pulsehms.util.Response;

import java.util.List;

public class AdminController {

    //AdminService adminService = new AdminService();


    public Response<Void> logout() {
        // TODO: call adminService.logout() — clear session, redirect to login
        return new Response<>(true, "Logged out successfully", null);
    }

    public Response<List<User>> refreshDashboard() {
        // TODO: call adminService.getAllUsers() — reload dashboard data
        return new Response<>(true, "Dashboard refreshed", null);
    }


    public Response<List<User>> searchUsers(String query) {
        if (query == null || query.isBlank()) {
            return new Response<>(false, "Search query cannot be empty", null);
        }
        // TODO: call adminService.searchUsers(query)
        return new Response<>(true, "Search successful", null);
    }

    public Response<User> addUser(String name, String email, String cnic,
                                  String password, String role) {
        if (name == null || name.isBlank()) {
            return new Response<>(false, "Name cannot be empty", null);
        }
        if (email == null || email.isBlank()) {
            return new Response<>(false, "Email cannot be empty", null);
        }
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            return new Response<>(false, "Email format is invalid", null);
        }
        if (cnic == null || cnic.isBlank()) {
            return new Response<>(false, "CNIC cannot be empty", null);
        }
        if (!cnic.matches("^\\d{5}-\\d{7}-\\d{1}$")) {
            return new Response<>(false, "CNIC must follow format: XXXXX-XXXXXXX-X", null);
        }
        if (password == null || password.isBlank()) {
            return new Response<>(false, "Password cannot be empty", null);
        }
        if (password.length() < 8) {
            return new Response<>(false, "Password must be at least 8 characters", null);
        }
        if (role == null || role.isBlank()) {
            return new Response<>(false, "Role must be selected", null);
        }
        // TODO: call adminService.addUser(name, email, cnic, password, role)
        return new Response<>(true, "User added successfully", null);
    }

    public Response<User> editUser(String userId, String name, String email, String role) {
        if (userId == null || userId.isBlank()) {
            return new Response<>(false, "No user selected for editing", null);
        }
        if (name == null || name.isBlank()) {
            return new Response<>(false, "Name cannot be empty", null);
        }
        if (email == null || email.isBlank()) {
            return new Response<>(false, "Email cannot be empty", null);
        }
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            return new Response<>(false, "Email format is invalid", null);
        }
        if (role == null || role.isBlank()) {
            return new Response<>(false, "Role must be selected", null);
        }
        // TODO: call adminService.editUser(userId, name, email, role)
        return new Response<>(true, "User updated successfully", null);
    }

    public Response<Void> deactivateUser(String userId) {
        if (userId == null || userId.isBlank()) {
            return new Response<>(false, "No user selected for deactivation", null);
        }
        // TODO: call adminService.deactivateUser(userId)
        return new Response<>(true, "User deactivated successfully", null);
    }

    // ─────────────────────────────────────────
    // VERIFY REQUESTS
    // ─────────────────────────────────────────

    public Response<List<?>> searchRequests(String query) {
        if (query == null || query.isBlank()) {
            return new Response<>(false, "Search query cannot be empty", null);
        }
        // TODO: call adminService.searchVerificationRequests(query)
        return new Response<>(true, "Search successful", null);
    }

    public Response<Void> approveRequest(String requestId) {
        if (requestId == null || requestId.isBlank()) {
            return new Response<>(false, "No request selected for approval", null);
        }
        // TODO: call adminService.processDecision(requestId, "APPROVED")
        return new Response<>(true, "Request approved successfully", null);
    }

    public Response<Void> rejectRequest(String requestId, String reason) {
        if (requestId == null || requestId.isBlank()) {
            return new Response<>(false, "No request selected for rejection", null);
        }
        if (reason == null || reason.isBlank()) {
            return new Response<>(false, "Rejection reason cannot be empty", null);
        }
        // TODO: call adminService.processDecision(requestId, "REJECTED", reason)
        return new Response<>(true, "Request rejected successfully", null);
    }
}