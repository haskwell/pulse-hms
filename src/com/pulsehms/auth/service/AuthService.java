package com.pulsehms.auth.service;

import com.pulsehms.shared.model.User;
import com.pulsehms.shared.repository.AuthRepository;
import com.pulsehms.shared.util.Response;

public class AuthService {

    private final AuthRepository authRepository = new AuthRepository();

    public Response<User> authenticate(String username, String password) {
        Response<User> res = authRepository.findByUsername(username);
        if (res.data() == null) {
            return new Response<>(false, "User does not exist", null);
        }
        if (checkPassword(password, res.data().getPasswordHash())) {
            return new Response<>(true, "Login successful", res.data());
        }
        else{
            return new Response<>(false, "Wrong password", null);
        }
    }
    public boolean checkPassword(String input, String stored) {
        return input.equals(stored);
    }
}