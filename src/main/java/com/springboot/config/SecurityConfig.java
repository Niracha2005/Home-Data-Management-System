package com.springboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // ✅ ปิด CSRF ทั้งหมด (เพราะใช้ Session-based authentication)
            .csrf(csrf -> csrf.disable())
            
            // ✅ Authorization Rules
            .authorizeHttpRequests(auth -> auth
                // ✅ อนุญาตทุก request
                .anyRequest().permitAll()
            )
            
            // ✅ ปิด form login ของ Spring Security
            .formLogin(form -> form.disable())
            
            // ✅ ปิด http basic authentication
            .httpBasic(basic -> basic.disable())
            
            // ✅ ปิด logout ของ Spring Security (ใช้ custom logout)
            .logout(logout -> logout.disable())
            
            // ✅ Headers (สำหรับ H2 Console ถ้ามี)
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}