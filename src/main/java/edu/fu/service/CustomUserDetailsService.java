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
        User user =  this.userService.findByUsernameWithRole(username).orElse(null);
        if(user == null){
            throw new UsernameNotFoundException("Không tìm thấy USER");
        }
        return new CustomUserDetails(user);
    }
}
