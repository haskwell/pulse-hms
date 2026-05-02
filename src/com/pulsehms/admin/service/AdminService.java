package com.pulsehms.admin.service;

import com.pulsehms.admin.repository.AdminRepository;
import com.pulsehms.shared.model.User;
import com.pulsehms.shared.util.Response;

import java.util.List;

public class AdminService {

    private final AdminRepository adminRepository = new AdminRepository();

    public Response<List<User>> getAllUsers(String roleFilter) {
        List<User> users = adminRepository.findAll(roleFilter);
        return new Response<>(true, "Users loaded", users);
    }

    public Response<List<User>> searchUsers(String keyword, String roleFilter) {
        if (keyword == null || keyword.isBlank()) {
            return getAllUsers(roleFilter);
        }
        List<User> users = adminRepository.search(keyword.trim(), roleFilter);
        return new Response<>(true, "Search complete", users);
    }

    public Response<User> addUser(String firstName, String lastName, String cnic,
                                  String role, String contact, String password) {

        if (isBlank(firstName) || isBlank(lastName) || isBlank(cnic)
                || isBlank(role) || isBlank(contact) || isBlank(password)) {
            return new Response<>(false, "All fields are required.", null);
        }

        if (!cnic.matches("^[0-9]{5}-[0-9]{7}-[0-9]{1}$")) {
            return new Response<>(false, "CNIC must be in format XXXXX-XXXXXXX-X.", null);
        }
        if (!contact.matches("^[0-9+\\-]{7,15}$")) {
            return new Response<>(false, "Contact must be 7–15 characters (digits, +, - only).", null);
        }

        if (adminRepository.existsByCnic(cnic)) {
            return new Response<>(false, "A user with this CNIC already exists.", null);
        }

        String baseUsername = (firstName + "." + lastName).toLowerCase().replaceAll("\\s+", "");
        String username = baseUsername;
        int suffix = 1;
        while (adminRepository.existsByUsername(username)) {
            username = baseUsername + suffix++;
        }

        User newUser = new User();
        newUser.setUsername    (username);
        newUser.setFirstName   (firstName.trim());
        newUser.setLastName    (lastName.trim());
        newUser.setCnic        (cnic.trim());
        newUser.setEmail       (username + "@pulse.local");
        newUser.setPhoneNumber (contact.trim());
        newUser.setPasswordHash(password);
        newUser.setGender      ("Other");
        newUser.setRole        (role);
        newUser.setActive      (true);

        int generatedId = adminRepository.save(newUser);
        if (generatedId == -1) {
            return new Response<>(false, "Database error: could not save user.", null);
        }
        newUser.setUserID(generatedId);

        boolean roleRowOk = adminRepository.insertRoleRow(generatedId, role);
        if (!roleRowOk) {
            return new Response<>(false,
                    "User saved but role-table insert failed. Check DB logs.", null);
        }

        return new Response<>(true,
                "User '" + username + "' created successfully (ID: " + generatedId + ").",
                newUser);
    }

    public Response<User> updateUser(User user) {

        if (user == null || user.getUserID() <= 0) {
            return new Response<>(false, "Invalid user — cannot update.", null);
        }

        if (isBlank(user.getFirstName()) || isBlank(user.getLastName())
                || isBlank(user.getCnic()) || isBlank(user.getPhoneNumber())
                || isBlank(user.getGender())) {
            return new Response<>(false,
                    "First name, last name, CNIC, phone, and gender are required.", null);
        }

        if (!user.getCnic().matches("^[0-9]{5}-[0-9]{7}-[0-9]{1}$")) {
            return new Response<>(false, "CNIC must be in format XXXXX-XXXXXXX-X.", null);
        }
        if (!user.getPhoneNumber().matches("^[0-9+\\-]{7,15}$")) {
            return new Response<>(false,
                    "Phone must be 7–15 characters (digits, +, - only).", null);
        }

        if (adminRepository.existsByCnicForOtherUser(user.getCnic(), user.getUserID())) {
            return new Response<>(false, "Another user already has this CNIC.", null);
        }

        boolean userRowOk = adminRepository.update(user);
        if (!userRowOk) {
            return new Response<>(false, "Database error: could not update user record.", null);
        }

        boolean roleRowOk = adminRepository.updateRoleSpecific(user);
        if (!roleRowOk) {
            return new Response<>(false,
                    "User record updated but role-specific data save failed. Check DB logs.", null);
        }

        return new Response<>(true,
                "User '" + user.getFullName() + "' updated successfully.", user);
    }

    public Response<Void> deactivateUser(int userId) {
        User existing = adminRepository.findById(userId);
        boolean isActive = existing.isActive();
        boolean res = adminRepository.updateStatus(userId, isActive);
        if(res){
            return new Response<>(true, "User status switched successfully.", null);
        }
        else{
            return new Response<>(false, "User status switch failed.", null);
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}