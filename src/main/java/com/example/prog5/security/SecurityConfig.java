package com.example.prog5.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
class SecurityConfig {
    @Bean
    PasswordEncoder bcrypt() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(final HttpSecurity security) throws Exception {
        return security
                .authorizeHttpRequests(requests -> {
                    requests.requestMatchers(HttpMethod.GET,
                                    "/", "/information","/museums/**", "/exhibits/**", "/api/museums/*/exhibits", "/register")
                            .permitAll();

                    requests.requestMatchers(HttpMethod.GET,
                                    "/webjars/**", "/js/**", "/css/**", "/images/**")
                            .permitAll();

                    requests.requestMatchers("/login", "/register")
                            .permitAll();

                    requests.anyRequest().authenticated();
                })
                .exceptionHandling(handling -> {
                    handling.authenticationEntryPoint((request, response, authException) -> {
                        if (request.getRequestURI().startsWith("/api")) {
                            response.setStatus(HttpStatus.FORBIDDEN.value());
                        } else {
                            response.sendRedirect("/login");
                        }
                    });
                })
                .formLogin(form -> form.loginPage("/login").permitAll())
                .build();
    }
}