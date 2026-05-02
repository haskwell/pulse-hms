package com.pulsehms.admin.service;

import com.pulsehms.admin.repository.AdminRepository;
import com.pulsehms.shared.model.User;
import com.pulsehms.util.Response;

import java.util.List;

public class AdminService {

    private final AdminRepository adminRepository = new AdminRepository();

    // ---------------------------------------------------------------
    // getAllUsers  –  fetch all users, optionally filtered by role
    // ---------------------------------------------------------------
    public Response<List<User>> getAllUsers(String roleFilter) {
        List<User> users = adminRepository.findAll(roleFilter);
        return new Response<>(true, "Users loaded", users);
    }

    // ---------------------------------------------------------------
    // searchUsers  –  keyword search across name / CNIC / ID
    // ---------------------------------------------------------------
    public Response<List<User>> searchUsers(String keyword, String roleFilter) {
        if (keyword == null || keyword.isBlank()) {
            return getAllUsers(roleFilter);
        }
        List<User> users = adminRepository.search(keyword.trim(), roleFilter);
        return new Response<>(true, "Search complete", users);
    }

    // ---------------------------------------------------------------
    // addUser  –  validate, persist to USERS, then insert role row
    // ---------------------------------------------------------------
    public Response<User> addUser(String firstName, String lastName, String cnic,
                                  String role, String contact, String password) {

        // ── 1. Field validation ──────────────────────────────────────
        if (isBlank(firstName) || isBlank(lastName) || isBlank(cnic)
                || isBlank(role) || isBlank(contact) || isBlank(password)) {
            return new Response<>(false, "All fields are required.", null);
        }

        if (!cnic.matches("^[0-9]{5}-[0-9]{7}-[0-9]{1}$")) {
            return new Response<>(false, "CNIC must be in format XXXXX-XXXXXXX-X.", null);
        }

        if (!contact.matches("^[0-9\\+\\-]{7,15}$")) {
            return new Response<>(false, "Contact must be 7-15 digits (digits, +, - only).", null);
        }

        // ── 2. Duplicate checks ──────────────────────────────────────
        if (adminRepository.existsByCnic(cnic)) {
            return new Response<>(false, "A user with this CNIC already exists.", null);
        }

        // Auto-generate username: firstname.lastname (lowercase)
        String baseUsername = (firstName + "." + lastName).toLowerCase()
                .replaceAll("\\s+", "");
        String username = baseUsername;
        int suffix = 1;
        while (adminRepository.existsByUsername(username)) {
            username = baseUsername + suffix++;
        }

        // ── 3. Build User object ─────────────────────────────────────
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setFirstName(firstName.trim());
        newUser.setLastName(lastName.trim());
        newUser.setCnic(cnic.trim());
        newUser.setEmail(username + "@pulse.local");   // placeholder email
        newUser.setPhoneNumber(contact.trim());
        newUser.setPasswordHash(password);             // plain for dev; hash in prod
        newUser.setGender("Other");                    // admin can edit later
        newUser.setRole(role);
        newUser.setActive(true);

        // ── 4. Persist ───────────────────────────────────────────────
        int generatedId = adminRepository.save(newUser);
        if (generatedId == -1) {
            return new Response<>(false, "Database error: could not save user.", null);
        }
        newUser.setUserID(generatedId);

        // ── 5. Insert role-specific row ──────────────────────────────
        boolean roleRowOk = adminRepository.insertRoleRow(generatedId, role);
        if (!roleRowOk) {
            return new Response<>(false,
                    "User saved but role-table insert failed. Check DB.", null);
        }

        return new Response<>(true,
                "User '" + username + "' created successfully (ID: " + generatedId + ").",
                newUser);
    }

    // ---------------------------------------------------------------
    // deactivateUser  –  sets IS_ACTIVE = 0
    // ---------------------------------------------------------------
    public Response<Void> deactivateUser(int userId) {
        if (userId <= 0) {
            return new Response<>(false, "No user selected.", null);
        }

        User existing = adminRepository.findById(userId);
        if (existing == null) {
            return new Response<>(false, "User not found.", null);
        }
        if (!existing.isActive()) {
            return new Response<>(false, "User is already inactive.", null);
        }

        boolean ok = adminRepository.updateStatus(userId, false);
        if (ok) {
            return new Response<>(true, "User deactivated successfully.", null);
        }
        return new Response<>(false, "Failed to deactivate user.", null);
    }

    // ---------------------------------------------------------------
    // private helpers
    // ---------------------------------------------------------------
    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}