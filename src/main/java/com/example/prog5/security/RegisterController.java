package com.example.prog5.security;

import com.example.prog5.controller.viewmodel.RegisterViewModel;
import com.example.prog5.domain.ApplicationUser;
import com.example.prog5.repository.ApplicationUserJpaRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterController {

    private final ApplicationUserJpaRepository applicationUserJpaRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterController(final ApplicationUserJpaRepository applicationUserJpaRepository,
                              final PasswordEncoder passwordEncoder) {
        this.applicationUserJpaRepository = applicationUserJpaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String index(@ModelAttribute("registerUser") final RegisterViewModel registerUser) {
        return "register";
    }

    @PostMapping
    public String register(@Valid @ModelAttribute("registerUser") final RegisterViewModel registerUser,
                           final BindingResult bindingResult,
                           final HttpServletRequest request) {

        if (applicationUserJpaRepository.existsByEmail(registerUser.getEmail())) {
            bindingResult.rejectValue("email", "email.exists", "This email is already in use");
        }

        if (bindingResult.hasErrors()) {
            return "register";
        }

        final ApplicationUser applicationUser = new ApplicationUser();
        applicationUser.setName(registerUser.getName());
        applicationUser.setEmail(registerUser.getEmail());
        applicationUser.setPassword(passwordEncoder.encode(registerUser.getPassword()));

        applicationUserJpaRepository.save(applicationUser);

        try {
            request.login(registerUser.getEmail(), registerUser.getPassword());
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }

        return "redirect:/";
    }
}