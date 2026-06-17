package edu.fu.service;

import edu.fu.entities.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserService userService;

    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = this.userService.findByUsernameWithRole(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy USER"));

        if ("PENDING".equals(user.getStatus())) {
            throw new org.springframework.security.authentication.DisabledException("Tài khoản chưa xác thực OTP!");
        }

        return new CustomUserDetails(user);
    }
}
