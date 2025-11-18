package com.dra_debora.dra_debora.domain.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll());
        return http.build();
    }

    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity http) throws
    // Exception {
    // http
    // // 1. Desabilita o CSRF (comum para APIs stateless)
    // .cors(Customizer.withDefaults())
    // .csrf(csrf -> csrf.disable())

    // // 2. Garante que a API é stateless (não cria sessão)
    // .sessionManagement(session ->
    // session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

    // .authorizeHttpRequests(auth -> auth
    // // Permite todas as outras requisições, desde que autenticadas
    // .anyRequest().authenticated())

    // // 3. Habilita a Autenticação Básica (HttpBasic)
    // .httpBasic(Customizer.withDefaults());

    // return http.build();
    // }

}