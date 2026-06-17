package edu.fu.service;

import edu.fu.Exception.UnverifiedUserException;
import edu.fu.dao.AuthDao;
import edu.fu.dao.RoleDao;
import edu.fu.dao.UserDao;
import edu.fu.dto.UserLoginRequest;
import edu.fu.dto.UserRequest;
import edu.fu.entities.Role;
import edu.fu.entities.RoleName;
import edu.fu.entities.User;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final AuthDao authDao;
    private final OtpService otpService;
    private final EmailService emailService;
    private final RoleDao roleDao;
    private final UserDao userDao;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public User register(UserRequest user) {

        if(authDao.isExisted(user.getEmail())) {
            throw new IllegalArgumentException("User already exists!");
        }
        if (!user.getPassword().equals(user.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match!");
        }

        User u = new User();
        u.setFullName(user.getFullName());
        u.setEmail(user.getEmail());
        u.setPasswordHash(passwordEncoder.encode(user.getPassword()));
        u.setStatus("PENDING");


        Role role = roleDao.findRoleByName(RoleName.ROLE_CANDIDATE);
        u.setRole(role);

        String otp= otpService.generateOtp();
        u.setOtpCode(otp);
        u.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
        authDao.register(u);

        emailService.sentOtp(user.getEmail(),otp);
        return u;
    }

    @Override
    @Transactional
    public boolean verifyOtp(String email, String otpInput) {
        User user = authDao.findByEmail(email);

        if (user != null && user.getOtpCode() != null
                && user.getOtpCode().equals(otpInput)
                && LocalDateTime.now().isBefore(user.getOtpExpiry())) {

            user.setStatus("ACTIVE");
            user.setOtpCode(null);
            user.setOtpExpiry(null);
            authDao.update(user);
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public void resentOtp(String email) {
        User u = authDao.findByEmail(email);
        if (u == null) throw new IllegalArgumentException("Email không tồn tại!");
        String newOtp = otpService.generateOtp();
        u.setOtpCode(newOtp);
        u.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        authDao.update(u);

        emailService.sentOtp(email, newOtp);
    }

    @Override
    public User login(UserLoginRequest request) {
        User user=authDao.findByEmail(request.getEmail());
        if(user==null) {
            throw new IllegalArgumentException("Email hoặc mật khẩu không chính xác");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Email hoặc mật khẩu không chính xác!");
        }
        if ("PENDING".equals(user.getStatus())) {
            throw new UnverifiedUserException("Tài khoản chưa được xác thực!");
        }

        return user;
    }
}
