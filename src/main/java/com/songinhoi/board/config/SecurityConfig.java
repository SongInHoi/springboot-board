package com.songinhoi.board.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((auth) -> auth
                        .requestMatchers("/h2-console/**").permitAll()  // H2 콘솔 허용 (
                        .anyRequest().permitAll()                      // 모든 요청 허용
                )
                .csrf(csrf -> csrf.disable()) // CSRF 보안 비활성화 (H2 콘솔 접근 위해)
                .headers(headers -> headers.frameOptions().disable()); // H2 콘솔 frame 허용

        return http.build();
    }
}
