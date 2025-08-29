package com.example.bookmanagement;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // disable CSRF (safe for stateless APIs)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/books/**").permitAll() // allow public access to /books/**
                        .anyRequest().authenticated()             // protect other routes
                )
                .httpBasic(Customizer.withDefaults()); // enable HTTP Basic Auth (optional)

        return http.build();
    }
}
