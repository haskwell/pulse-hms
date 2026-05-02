package com.pulsehms.admin.controller;

import com.pulsehms.admin.service.AdminService;
import com.pulsehms.shared.model.User;
import com.pulsehms.shared.util.Response;

import java.util.List;

public class AdminController {

    private final AdminService adminService = new AdminService();

    public Response<List<User>> getAllUsers(String roleFilter) {
        return adminService.getAllUsers(roleFilter);
    }

    public Response<List<User>> searchUsers(String keyword, String roleFilter) {
        return adminService.searchUsers(keyword, roleFilter);
    }

    public Response<User> addUser(String firstName, String lastName, String cnic,
                                  String role, String contact, String password) {

        if (isBlank(firstName) || isBlank(lastName) || isBlank(cnic)
                || isBlank(role) || isBlank(contact) || isBlank(password)) {
            return new Response<>(false, "All fields must be filled before adding a user.", null);
        }

        return adminService.addUser(firstName, lastName, cnic, role, contact, password);
    }

    public Response<User> updateUser(User user) {
        if (user == null) {
            return new Response<>(false, "No user provided for update.", null);
        }
        return adminService.updateUser(user);
    }

    public Response<Void> deactivateUser(int userId) {
        if (userId <= 0) {
            return new Response<>(false, "Please select a user from the table first.", null);
        }
        return adminService.deactivateUser(userId);
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}