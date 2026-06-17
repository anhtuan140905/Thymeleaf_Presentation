package edu.fu.service;

import edu.fu.dto.UserRequest;
import edu.fu.entities.User;

public interface AuthService {
    User register(UserRequest user);
}

