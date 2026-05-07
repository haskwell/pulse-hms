package com.pulsehms.auth.service;

import com.pulsehms.shared.model.User;
import com.pulsehms.shared.repository.interfaces.*;
import com.pulsehms.shared.repository.repositories.*;
import com.pulsehms.shared.util.PasswordUtils;
import com.pulsehms.shared.util.Response;

public class AuthService {

    private final IAuthRepository authRepository;

    public AuthService(IAuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public Response<User> authenticate(String username, String password) {
        Response<User> res = authRepository.findByUsername(username);
        if (!res.success()) {
            return new Response<>(false, res.message(), null);
        }
        if (checkPassword(password, res.data().getPasswordHash())) {
            return new Response<>(true, "Login successful", res.data());
        }
        else{
            return new Response<>(false, "Wrong password", null);
        }
    }
    public boolean checkPassword(String input, String stored) {
        try {
            return PasswordUtils.check(input, stored);
        } catch (Exception e) {
            return false;
        }
    }
}