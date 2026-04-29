package com.example.prog5.service;

import com.example.prog5.controller.viewmodel.RegisterViewModel;
import com.example.prog5.domain.ApplicationUser;
import com.example.prog5.domain.enums.Role;
import com.example.prog5.repository.ApplicationUserJpaRepository;
import com.example.prog5.service.interfaces.user.ApplicationUserCommandService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ApplicationUserServiceSpringDataImpl implements ApplicationUserCommandService {

    private final ApplicationUserJpaRepository applicationUserJpaRepository;
    private final PasswordEncoder passwordEncoder;

    public ApplicationUserServiceSpringDataImpl(final ApplicationUserJpaRepository applicationUserJpaRepository,
                                                final PasswordEncoder passwordEncoder) {
        this.applicationUserJpaRepository = applicationUserJpaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void registerUser(final RegisterViewModel registerViewModel) {
        final ApplicationUser applicationUser = new ApplicationUser();
        applicationUser.setName(registerViewModel.getName());
        applicationUser.setEmail(registerViewModel.getEmail());
        applicationUser.setPassword(passwordEncoder.encode(registerViewModel.getPassword()));
        applicationUser.setRole(Role.USER);

        applicationUserJpaRepository.save(applicationUser);
    }

    @Override
    public boolean emailExists(final String email) {
        return applicationUserJpaRepository.existsByEmail(email);
    }
}