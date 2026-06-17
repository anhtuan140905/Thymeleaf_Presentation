package edu.fu.controller;

import edu.fu.Exception.UnverifiedUserException;
import edu.fu.dto.UserLoginRequest;
import edu.fu.dto.UserRequest;
import edu.fu.dto.VerifyOtp;
import edu.fu.entities.User;
import edu.fu.service.AuthService;
import edu.fu.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }


    @GetMapping("/login")
    public String getLoginPage(@RequestParam(value = "error", required = false) String error,
                               HttpServletRequest request,
                               Model model) {
        if (error != null) {
            String sessionError = (String) request.getSession().getAttribute("error");
            model.addAttribute("error", sessionError != null ? sessionError : "Email hoặc mật khẩu không chính xác!");
            request.getSession().removeAttribute("error");
        }
        return "auth/login";
    }

//    @PostMapping("/login")
//    public String processLogin(@ModelAttribute UserLoginRequest loginRequest,
//                               HttpServletRequest request,
//                               Model model) {
//        try {
//            User user = authService.login(loginRequest);
//            request.getSession().setAttribute("loggedInUser", user);
//            return "redirect:/home";
//        } catch (UnverifiedUserException e) {
//            request.getSession().setAttribute("email_to_verify", loginRequest.getEmail());
//            return "redirect:/auth/verify";
//        } catch (IllegalArgumentException e) {
//            model.addAttribute("error", e.getMessage());
//            return "auth/login";
//        }
//    }

    @GetMapping("/register")
    public String getRegisterPage(Model model){
        model.addAttribute("registerUser", new UserRequest());
        return "auth/register";
    }

    @PostMapping("/register")
    public String processRegister(@ModelAttribute UserRequest userRequest, Model model, HttpServletRequest request) {
        try {
            this.authService.register(userRequest);
            request.getSession().setAttribute("email_to_verify", userRequest.getEmail());
            return "redirect:/auth/verify";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "auth/register";
        }
    }

    @PostMapping("/verify")
    public String processVerify(@ModelAttribute("verifyOtp") VerifyOtp verifyOtp, HttpServletRequest request) {
        String email = (String) request.getSession().getAttribute("email_to_verify");

        if (email == null) return "redirect:/auth/login";

        boolean isSuccess = authService.verifyOtp(email, verifyOtp.getOtp());

        if (isSuccess) {
            request.getSession().removeAttribute("email_to_verify");
            return "redirect:/auth/login?verified";
        } else {
            return "redirect:/auth/verify?error";
        }
    }
    @PostMapping("/resent-otp")
    public String resentOtp(HttpServletRequest request){
        Object emailObj = request.getSession().getAttribute("email_to_verify");

        if (emailObj == null) {
            return "redirect:/auth/register";
        }

        authService.resentOtp(emailObj.toString());
        return "redirect:/auth/verify";
    }
    @GetMapping("/verify")
    public String getVerifyPage(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", "Mã OTP không đúng hoặc đã hết hạn!");
        }
        model.addAttribute("verifyOtp", new VerifyOtp());
        return "auth/verify";
    }
}