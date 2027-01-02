package com.kodex.employee_portal.config;

import com.kodex.employee_portal.security.KeycloakJwtAuthenticationConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/v1/auth/**", "/auth/**", "/actuator/health", "/actuator/info").permitAll()
//                        .requestMatchers("/api/v1/auth/register").permitAll()
                        .requestMatchers("/api/v1/admin/**", "/v1/admin/**", "/admin/**").hasRole("HR")
                        .requestMatchers("/api/v1/users/**", "/v1/users/**", "/users/**").hasAnyRole("EMPLOYEE", "HR")
                        .requestMatchers("/actuator/metrics").hasRole("HR")
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                .jwtAuthenticationConverter(new KeycloakJwtAuthenticationConverter())
                        )
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                );

        return http.build();
    }
}