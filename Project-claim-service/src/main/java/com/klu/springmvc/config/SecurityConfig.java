
package com.klu.springmvc.config;

import com.klu.springmvc.security.JwtAuthenticationFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .authorizeHttpRequests(auth -> auth

                // Swagger - Public Access
                .requestMatchers(
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/v3/api-docs/**"
                ).permitAll()

                // Admin endpoints
                .requestMatchers("/claims/admin/**")
                .hasRole("ADMIN")

                // Create claim
                .requestMatchers(HttpMethod.POST, "/claims")
                .hasAnyRole("USER", "ADMIN")

                // View all claims
                .requestMatchers(HttpMethod.GET, "/claims")
                .hasAnyRole("ADMIN", "AGENT")

                // Delete claims
                .requestMatchers(HttpMethod.DELETE, "/claims/**")
                .hasRole("ADMIN")

                // View individual claims
                .requestMatchers(HttpMethod.GET, "/claims/**")
                .hasAnyRole("USER", "ADMIN", "AGENT")

                // Everything else requires authentication
                .anyRequest().authenticated()
            )

            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
