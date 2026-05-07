package com.pulsehms.auth.controller;
import com.pulsehms.shared.model.User;
import com.pulsehms.auth.service.AuthService;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;

public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    public Response<User> login(String username, String password) {

        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return new Response<>(false, "Fields cannot be empty", null);
        }
        Response<User> response = authService.authenticate(username, password);
        if(response.success()) {
            Session.setCurrentUser(response.data());
        }
        else{
            return new Response<>(false, response.message(), null);
        }
        if(!response.data().isActive()) {
            return new Response<>(false, "You have been banned", null);
        }
        return response;
    }
}
