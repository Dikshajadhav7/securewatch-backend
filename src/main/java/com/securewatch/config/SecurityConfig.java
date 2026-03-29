package com.securewatch.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/logs/**").permitAll()
                        .requestMatchers("/alerts/**").permitAll()
                        .requestMatchers("/dashboard/**").permitAll()
                        .requestMatchers("/simulation/**").permitAll()
                        .requestMatchers("/settings/**").permitAll()
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}