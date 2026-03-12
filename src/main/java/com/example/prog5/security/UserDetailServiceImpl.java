package com.example.prog5.security;

import com.example.prog5.domain.ApplicationUser;
import com.example.prog5.repository.ApplicationUserJpaRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailServiceImpl implements UserDetailsService {
    private final ApplicationUserJpaRepository applicationUserJpaRepository;

    public UserDetailServiceImpl(final ApplicationUserJpaRepository applicationUserJpaRepository) {
        this.applicationUserJpaRepository = applicationUserJpaRepository;
    }

    @Override
    public UserDetails loadUserByUsername(final String username)
            throws UsernameNotFoundException {
        final ApplicationUser applicationUser = applicationUserJpaRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));

        return User.withUsername(applicationUser.getName())
                .password(applicationUser.getPassword())
                .build();
    }
}