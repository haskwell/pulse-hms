package com.pulsehms.controller;
import com.pulsehms.model.User;
import com.pulsehms.service.AuthService;
import com.pulsehms.util.Session;

public class AuthController {

    AuthService authService = new AuthService();
    private boolean isLoggedIn = false;

    public boolean login(String username, String password) {

        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return false;
        }

        User user = authService.authenticate(username, password);
        Session.getInstance().setCurrentUser(user);
        if(user != null){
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

}
