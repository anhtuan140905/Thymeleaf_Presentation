package edu.fu.config;

import edu.fu.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;
    private final PasswordEncoder passwordEncoder;

    public WebSecurityConfig(CustomUserDetailsService customUserDetailsService, PasswordEncoder passwordEncoder) {
        this.customUserDetailsService = customUserDetailsService;
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(customUserDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
        return daoAuthenticationProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(auth -> auth
                        // Cấu hình cụ thể để tránh đè lên các trang khác
                        .requestMatchers("/", "/auth/**", "/css/**", "/js/**", "/images/**").permitAll()
                        .requestMatchers("/jobs/**").hasAuthority("ROLE_HR")
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                        .invalidSessionUrl("/auth/login?expired=true")
                )
                .formLogin(form -> form
                        .loginPage("/auth/login") // Trang login của bạn
                        .loginProcessingUrl("/auth/login") // URL nhận dữ liệu POST
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .successHandler(customSuccessHandler())
                        .failureHandler(authenticationFailureHandler())
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/perform_logout")
                        .logoutSuccessUrl("/auth/login?logout=true") // Sửa lại đúng đường dẫn
                        .permitAll()
                )
                .csrf(csrf -> csrf.disable());

        return http.build();
    }

    @Bean
    public AuthenticationSuccessHandler customSuccessHandler() {
        return (request, response, authentication) -> {
            boolean isHR = authentication.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_HR"));

            if (isHR) response.sendRedirect(request.getContextPath() + "/jobs/job_management");
            else response.sendRedirect(request.getContextPath() + "/");
        };
    }

    @Bean
    public AuthenticationFailureHandler authenticationFailureHandler() {
        return (request, response, exception) -> {
            // Nếu tài khoản bị vô hiệu hóa (PENDING)
            if (exception instanceof org.springframework.security.authentication.DisabledException) {
                // 1. Lấy email người dùng đã nhập vào form đăng nhập
                String email = request.getParameter("email");

                // 2. Lưu email vào session để AuthController biết tài khoản nào đang cần xác thực
                request.getSession().setAttribute("email_to_verify", email);

                // 3. Chuyển hướng thẳng sang trang verify OTP
                response.sendRedirect(request.getContextPath() + "/auth/verify");
                return;
            }

            // Các lỗi đăng nhập khác (Sai mật khẩu, sai email) thì quay về login
            String errorMessage = "Email hoặc mật khẩu không chính xác!";
            request.getSession().setAttribute("error", errorMessage);
            response.sendRedirect(request.getContextPath() + "/auth/login?error=true");
        };
    }
}