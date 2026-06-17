package edu.fu.service;

import edu.fu.dao.AuthDao;
import edu.fu.dao.RoleDao;
import edu.fu.dao.UserDao;
import edu.fu.dao.UserDaoImpl;
import edu.fu.dto.UserRequest;
import edu.fu.entities.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service("UserService")
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements  UserService{
    private final UserDao userDao;

    @Override
    public Optional<User> findByUsernameWithRole(String username) {
        return this.userDao.findByUsernameWithRole(username);
    }
}
