package com.libreria.libreria2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Deshabilita CSRF para pruebas con Postman
                .csrf(csrf -> csrf.disable())

                // Configura las rutas públicas
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/usuarios/**").permitAll() //  nuestras rutas públicas
                        .anyRequest().authenticated()
                )

                // Deshabilita login básico por defecto
                .httpBasic(httpBasic -> httpBasic.disable())
                .formLogin(form -> form.disable());

        return http.build();
    }
}

