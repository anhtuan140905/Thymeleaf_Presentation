package edu.fu.service;

import edu.fu.dao.AuthDao;
import edu.fu.dao.RoleDao;
import edu.fu.dao.UserDao;
import edu.fu.dao.UserDaoImpl;
import edu.fu.dto.UserRequest;
import edu.fu.entities.RoleName;
import edu.fu.entities.User;
import jakarta.transaction.Transactional;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service("UserService")
@Transactional
public class UserServiceImpl implements AuthService, UserService{

    private final AuthDao authDao;
    private final RoleDao roleDao;
    private final UserDao userDao;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(AuthDao authDao, RoleDao roleDao, UserDaoImpl userDao, PasswordEncoder passwordEncoder) {
        this.authDao = authDao;
        this.roleDao = roleDao;
        this.userDao = userDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(UserRequest user) {
        User u = new User();
        u.setFullName(user.getFullName());
        System.out.println(u.getFullName());
        u.setEmail(user.getEmail());
        u.setPasswordHash(passwordEncoder.encode(user.getPassword()));
        u.setRole(this.roleDao.findRoleByName(RoleName.ROLE_CANDIDATE));
        return this.authDao.register(u);
    }


    @Override
    public Optional<User> findByUsernameWithRole(String username) {
        return this.userDao.findByUsernameWithRole(username);
    }
}
