package edu.fu.service;

import edu.fu.entities.User;

import java.util.Optional;

public interface UserService {
    Optional<User> findByUsernameWithRole(String username);
}
