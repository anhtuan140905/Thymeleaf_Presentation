package edu.fu.dao;

import edu.fu.dto.UserRequest;
import edu.fu.entities.User;

public interface AuthDao {
//    User login(String email, String password);

    User register(User user);

    boolean isExisted(String email);

    User findByEmail(String email);

    void update(User user);
}
