package com.amar.day24;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService users(
            PasswordEncoder encoder,
            @Value("${DEMO_STUDENT_PASSWORD}") String studentPassword,
            @Value("${DEMO_COMPANY_PASSWORD}") String companyPassword,
            @Value("${DEMO_ADMIN_PASSWORD}") String adminPassword) {
        return new InMemoryUserDetailsManager(
                User.withUsername("student")
                        .password(encoder.encode(studentPassword)).roles("STUDENT").build(),
                User.withUsername("company")
                        .password(encoder.encode(companyPassword)).roles("COMPANY").build(),
                User.withUsername("admin")
                        .password(encoder.encode(adminPassword)).roles("ADMIN").build()
        );
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/api/public").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/student").hasRole("STUDENT")
                .requestMatchers(HttpMethod.GET, "/api/company").hasRole("COMPANY")
                .requestMatchers(HttpMethod.GET, "/api/admin").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/profile").authenticated()
                .anyRequest().denyAll())
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .httpBasic(Customizer.withDefaults());
        // All demonstrated endpoints are read-only GETs; keep CSRF protection enabled.
        return http.build();
    }
}
