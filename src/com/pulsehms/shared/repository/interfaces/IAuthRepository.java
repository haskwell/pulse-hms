package com.pulsehms.shared.repository.interfaces;

import com.pulsehms.shared.model.User;
import com.pulsehms.shared.util.Response;

public interface IAuthRepository {
    Response<User> findByUsername(String username);
}