package com.cpan228.macbookneo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                // Public pages
                .requestMatchers(
                    "/",
                    "/login",
                    "/register",
                    "/about",
                    "/buying-guide",
                    "/css/**",
                    "/js/**",
                    "/images/**"
                ).permitAll()

                // Admin area - ADMIN only
                .requestMatchers("/admin/**")
                .hasRole("ADMIN")

                // Add Product - STAFF or ADMIN only
                .requestMatchers(
                    HttpMethod.GET,
                    "/products/new"
                ).hasAnyRole("STAFF", "ADMIN")

                .requestMatchers(
                    HttpMethod.POST,
                    "/products"
                ).hasAnyRole("STAFF", "ADMIN")

                // Public product browsing
                .requestMatchers(
                    HttpMethod.GET,
                    "/products"
                ).permitAll()

                .requestMatchers(
                    HttpMethod.GET,
                    "/products/*"
                ).permitAll()

                // Everything else requires login
                .anyRequest()
                .authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}