package com.cpan228.macbookneo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                // Public informational pages
                .requestMatchers(
                    "/",
                    "/about",
                    "/buying-guide",
                    "/register",
                    "/css/**",
                    "/js/**",
                    "/images/**"
                ).permitAll()

                // Creating products will eventually be STAFF/ADMIN only
                .requestMatchers("/products/new")
                    .hasAnyRole("STAFF", "ADMIN")

                .requestMatchers(HttpMethod.POST, "/products")
                    .hasAnyRole("STAFF", "ADMIN")

                // Product catalog/details are public
                .requestMatchers(HttpMethod.GET, "/products/**")
                    .permitAll()

                // Everything else needs login
                .anyRequest()
                    .authenticated()
            )

            // Keep Spring's default login page for now
            .formLogin(Customizer.withDefaults())

            .logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
            );

        return http.build();
    }
}