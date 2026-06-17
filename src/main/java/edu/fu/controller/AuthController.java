package edu.fu.controller;

import edu.fu.dto.UserRequest;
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
    public String processLogin(){
        return "auth/login";
    }

    @GetMapping("/register")
    public String getRegisterPage(Model model){
        model.addAttribute("registerUser", new UserRequest());
        return "auth/register";
    }

    @PostMapping("/register")
    public String processRegister(@ModelAttribute UserRequest userRequest, HttpServletRequest request) {
        this.authService.register(userRequest);

        return "redirect:/auth/login";
    }
}