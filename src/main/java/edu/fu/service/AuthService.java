package edu.fu.service;

import edu.fu.dto.UserLoginRequest;
import edu.fu.dto.UserRequest;
import edu.fu.entities.User;

public interface AuthService {
    User register(UserRequest user);

    boolean verifyOtp(String email, String otpInput);
    void resentOtp(String email);
    User login(UserLoginRequest user);
}

