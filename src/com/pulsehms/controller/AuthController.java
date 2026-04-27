package com.pulsehms.controller;
import com.pulsehms.model.User;
import com.pulsehms.service.AuthService;
import com.pulsehms.util.Session;

public class AuthController {

    AuthService authService = new AuthService();

    public boolean login(String username, String password) {

        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return false;
        }

        User user = authService.authenticate(username, password);
        if(user != null){
            Session.setCurrentUser(user);
            return true;
        }

        return false;
    }

}
