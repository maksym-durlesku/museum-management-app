package com.example.prog5.security;

import com.example.prog5.domain.ApplicationUser;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;
import java.util.List;

public class CustomUser extends User {
    private final int userId;

    private CustomUser(final String username,
                       @Nullable final String password,
                       final Collection<? extends GrantedAuthority> authorities,
                       final int userId) {
        super(username, password, authorities);
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }

    public static CustomUser forApplicationUser(final ApplicationUser applicationUser) {
        return new CustomUser(
                applicationUser.getEmail(),
                applicationUser.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + applicationUser.getRole().name())),
                applicationUser.getId()
        );
    }
}