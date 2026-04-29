package com.example.prog5.security;

import com.example.prog5.controller.viewmodel.RegisterViewModel;
import com.example.prog5.service.interfaces.user.ApplicationUserCommandService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {

    private final ApplicationUserCommandService applicationUserCommandService;

    public RegisterController(final ApplicationUserCommandService applicationUserCommandService) {
        this.applicationUserCommandService = applicationUserCommandService;
    }

    @GetMapping
    public String index(@ModelAttribute("registerUser") final RegisterViewModel registerUser) {
        return "register";
    }

    @PostMapping
    public String register(@Valid @ModelAttribute("registerUser") final RegisterViewModel registerUser,
                           final BindingResult bindingResult,
                           final HttpServletRequest request) {

        if (applicationUserCommandService.emailExists(registerUser.getEmail())) {
            bindingResult.rejectValue("email", "email.exists", "This email is already in use");
        }

        if (bindingResult.hasErrors()) {
            return "register";
        }

        applicationUserCommandService.registerUser(registerUser);

        try {
            request.login(registerUser.getEmail(), registerUser.getPassword());
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }

        return "redirect:/";
    }
}