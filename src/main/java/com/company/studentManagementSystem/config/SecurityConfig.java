package com.company.studentManagementSystem.config;

import com.company.studentManagementSystem.security.PlainTextPasswordEncoder;
import com.company.studentManagementSystem.security.StudentUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final StudentUserDetailsService studentUserDetailsService;

    public SecurityConfig(StudentUserDetailsService studentUserDetailsService) {
        this.studentUserDetailsService = studentUserDetailsService;
    }

    @Bean
    public InMemoryUserDetailsManager adminUserDetailsService() {
        UserDetails admin = User.builder()
                .username("admin")
                .password(new BCryptPasswordEncoder().encode("admin123"))
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(admin);
    }

    @Bean
    public DaoAuthenticationProvider adminAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(adminUserDetailsService());
        provider.setPasswordEncoder(new BCryptPasswordEncoder());
        return provider;
    }

    @Bean
    public DaoAuthenticationProvider studentAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(studentUserDetailsService);
        provider.setPasswordEncoder(new PlainTextPasswordEncoder());
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // public
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/swagger-ui.html",
                                "/h2-console/**"
                        ).permitAll()

                        // admin-only
                        .requestMatchers(HttpMethod.POST, "/students").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/students/search").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/courses").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/courses/assign").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/courses/*/students").hasRole("ADMIN")

                        // student-only
                        .requestMatchers("/students/me/**").hasRole("STUDENT")
                        .requestMatchers(HttpMethod.GET, "/students/me").hasRole("STUDENT")
                        .requestMatchers(HttpMethod.PUT, "/students/me").hasRole("STUDENT")

                        .requestMatchers("/auth/login").authenticated()

                        .anyRequest().authenticated()
                )

                .authenticationProvider(adminAuthProvider())
                .authenticationProvider(studentAuthProvider())

                .headers(headers -> headers.frameOptions(frame -> frame.disable()))

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
