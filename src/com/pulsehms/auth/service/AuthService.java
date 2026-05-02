package com.pulsehms.auth.service;

import com.pulsehms.shared.model.User;
import com.pulsehms.auth.repository.AuthRepository;
import com.pulsehms.shared.util.Response;

public class AuthService {

    private final AuthRepository authRepository = new AuthRepository();

    public Response<User> authenticate(String username, String password) {
        User user = authRepository.findByUsername(username);
        if (user == null) {
            return new Response<>(false, "User does not exist", null);
        }
        if (checkPassword(password, user.getPasswordHash())) {
            return new Response<>(true, "Login successful", user);
        }
        else{
            return new Response<>(false, "Wrong password", null);
        }
    }

    public boolean checkPassword(String input, String stored) {
        return input.equals(stored);
    }
}