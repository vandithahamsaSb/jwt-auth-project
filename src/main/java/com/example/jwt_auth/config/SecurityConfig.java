package com.example.jwt_auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    // 🔐 BCrypt Bean
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 🔐 Security Filter Chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // ❌ Disable CSRF (required for H2 + APIs)
            .csrf(csrf -> csrf.disable())

            // ✅ Allow H2 Console to load in browser (iframe fix)
            .headers(headers -> headers
                .frameOptions(frame -> frame.disable())
            )

            // 🔓 Allow public endpoints
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/h2-console/**").permitAll()  // H2 console
                .requestMatchers("/auth/**").permitAll()        // login/register endpoints
                .anyRequest().authenticated()                   // secure others
            )

            // ❌ Disable default login form
            .formLogin(form -> form.disable());

        return http.build();
    }
}