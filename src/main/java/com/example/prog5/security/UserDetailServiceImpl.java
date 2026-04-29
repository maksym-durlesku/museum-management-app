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
        return applicationUserJpaRepository.findByEmail(username)
                .map(CustomUser::forApplicationUser)
                .orElseThrow(() -> new UsernameNotFoundException(username));
    }
}