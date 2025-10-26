package com.hoang.security.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final ApiKeyFilter apiKeyFilter;

    @Bean
    public SecurityFilterChain mainSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/internal/**", "/public/**") // ✅ optional, chỉ áp dụng filter chain này cho 2 nhóm
                .addFilterBefore(apiKeyFilter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**").permitAll()
                        .requestMatchers("/internal/**").permitAll() // ✅ Cho phép vào internal API
                        .anyRequest().authenticated()
                )
                .csrf(csrf -> csrf.disable()); // ✅ Cách mới không bị warning
        return http.build();
    }
}

