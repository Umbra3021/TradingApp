package com.Umbra.TradingApp.common.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@RequiredArgsConstructor
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{
        // JWT authentication is stateless, so CSRF protection
        // is unnecessary for our REST API.
            http.csrf(AbstractHttpConfigurer::disable)

                    // Tell Spring Security not to create HTTP sessions.
                    // Every request must authenticate using a JWT.
                    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                    // Public endpoints that do not require authentication.
                    // Users need access to these before they have a JWT.
                    .authorizeHttpRequests(auth -> auth.requestMatchers("/api/users/login","/api/users/register")
                            .permitAll().anyRequest().authenticated())

                    // Execute our JWT filter before Spring's default
                    // UsernamePasswordAuthenticationFilter so that
                    // SecurityContext is populated early.
                    .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

            return http.build();
    }
}
