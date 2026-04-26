package com.pulsehms.controller;
import com.pulsehms.model.User;
import com.pulsehms.service.AuthService;

public class AuthController {

    AuthService authService = new AuthService();
    private User currentUser;
    private boolean isLoggedIn = false;

    public boolean login(String username, String password) {

        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return false;
        }

        User user = authService.authenticate(username, password);

        if(user != null){
            currentUser = user;
            isLoggedIn = true;
            return true;
        }

        return false;
    }

    public void logout() {
        isLoggedIn = false;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public User getCurrentUser() {
        return currentUser;
    }

}
