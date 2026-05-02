package com.pulsehms.admin.controller;

import com.pulsehms.admin.service.AdminService;
import com.pulsehms.shared.model.User;
import com.pulsehms.util.Response;

import java.util.List;

public class AdminController {

    private final AdminService adminService = new AdminService();

    // ---------------------------------------------------------------
    // getAllUsers
    // ---------------------------------------------------------------
    public Response<List<User>> getAllUsers(String roleFilter) {
        return adminService.getAllUsers(roleFilter);
    }

    // ---------------------------------------------------------------
    // searchUsers
    // ---------------------------------------------------------------
    public Response<List<User>> searchUsers(String keyword, String roleFilter) {
        return adminService.searchUsers(keyword, roleFilter);
    }

    // ---------------------------------------------------------------
    // addUser  –  called by UI's Add button
    //   Mirrors AuthController.login() pattern: validate inputs at
    //   controller level first, then delegate to service.
    // ---------------------------------------------------------------
    public Response<User> addUser(String firstName, String lastName, String cnic,
                                  String role, String contact, String password) {

        if (isBlank(firstName) || isBlank(lastName) || isBlank(cnic)
                || isBlank(role) || isBlank(contact) || isBlank(password)) {
            return new Response<>(false, "All fields must be filled before adding a user.", null);
        }

        return adminService.addUser(firstName, lastName, cnic, role, contact, password);
    }

    // ---------------------------------------------------------------
    // deactivateUser  –  called by sequence-diagram "Remove User" branch
    // ---------------------------------------------------------------
    public Response<Void> deactivateUser(int userId) {
        if (userId <= 0) {
            return new Response<>(false, "Please select a user from the table first.", null);
        }
        return adminService.deactivateUser(userId);
    }

    // ---------------------------------------------------------------
    // helper
    // ---------------------------------------------------------------
    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}