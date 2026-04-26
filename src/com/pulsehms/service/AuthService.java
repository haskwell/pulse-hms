package com.pulsehms.service;

import com.pulsehms.model.User;
import com.pulsehms.repository.AuthRepository;

public class AuthService {

    private AuthRepository authRepository = new AuthRepository();

    public User authenticate(String username, String password) {
        User user = authRepository.findByUsername(username);

        if (user == null) return null;

        if (checkPassword(password, user.getPassword_hash())) {
            return user;
        }

        return null;
    }

    public boolean checkPassword(String input, String stored) {
        return input.equals(stored);
    }
}