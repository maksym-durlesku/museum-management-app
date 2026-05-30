package com.example.prog5.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableMethodSecurity
class SecurityConfig {
    @Bean
    @Order(1)
    SecurityFilterChain webApiSecurityFilterChain(final HttpSecurity security) throws Exception {
        return security
                .securityMatcher("/api/**")
                .cors(cors -> {})

                // Normal app - notLoggedIn user cannot add museum
                .authorizeHttpRequests(http -> http
                        .requestMatchers(HttpMethod.GET, "/api/museums/**").permitAll()
                        .anyRequest().authenticated())

                // Client week 10 - notLoggedIn user can add museum(should be changed also method Add in MuseumApiController)
//                .csrf(csrf -> csrf.ignoringRequestMatchers("/api/museums"))
//                .authorizeHttpRequests(http -> http
//                        .requestMatchers(HttpMethod.GET, "/api/museums/**").permitAll()
//                        .requestMatchers(HttpMethod.POST, "/api/museums").permitAll()
//                        .anyRequest().authenticated())

                .exceptionHandling(handling -> handling.authenticationEntryPoint(
                        new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .build();
    }

    @Bean
    public WebMvcConfigurer corsConfig() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(final CorsRegistry registry) {
                registry.addMapping("/api/museums/**")
                        .allowedOrigins("http://localhost:9000")
                        .allowedMethods("GET")
                        .allowedHeaders("*");
                registry.addMapping("/api/museums")
                        .allowedOrigins("http://localhost:9000")
                        .allowedMethods("POST")
                        .allowedHeaders("*");
            }
        };
    }

    @Bean
    @Order(2)
    SecurityFilterChain securityFilterChain(final HttpSecurity security) throws Exception {
        return security
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers("/museums/import").hasRole("ADMIN")
                        .requestMatchers("/museums/add", "/exhibits/add").authenticated()
                        .requestMatchers(HttpMethod.GET, "/", "/information", "/museums/**", "/exhibits/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/js/**", "/css/**", "/images/**").permitAll()
                        .requestMatchers("/login", "/register").permitAll()
                        .anyRequest().authenticated())
                .formLogin(form -> form.loginPage("/login").permitAll())
                .build();
    }

    @Bean
    BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
