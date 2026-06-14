package edu.fu.dao;

import edu.fu.entities.User;

import java.util.Optional;

public interface UserDao {
    Optional<User> findByUsernameWithRole(String username);
}
