package com.springedumanager.web.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración encargada de gestionar los permisos de acceso
 * de los usuarios.
 * 
 * Protege y maneja las vistas, otorgando acceso de acuerdo al
 * rol asignado. 
 *
 * @author Valeria Oliva Valdes
 * @version 1.0
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
        /**
         * Bean que permite realizar la encriptación
         * de las contraseñas de los usuarios registrados.
         * 
         * @return objeto {@code BCryptPasswordEncoder} que
         *         permite encriptar contraseñas.
         */
        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        /**
         * Filtro de seguridad que gestiona el acceso a las 
         * rutas de la aplicación según los roles de los
         * usuarios.
         * 
         * @param http objeto {@code HttpSecurity} utilizado para
         *             configurar las reglas de seguridad.
         * @return configuración de seguridad con los permisos 
         *         definidos según el rol del usuario.
         */
        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) {
                http
                                .csrf(csrf -> csrf.disable())
                                .authorizeHttpRequests(
                                                auth -> auth
                                                                .requestMatchers(
                                                                                "/",
                                                                                "/register",
                                                                                "/register/**",
                                                                                "/login",
                                                                                "/css/**",
                                                                                "/image/**",
                                                                                "/javascript/**")
                                                                .permitAll()
                                                                .requestMatchers("/courses/**").hasRole("ADMIN")
                                                                .requestMatchers("/api/**").permitAll()
                                                                .anyRequest()
                                                                .authenticated())
                                .formLogin(
                                                form -> form
                                                                .loginPage("/login")
                                                                .usernameParameter("email")
                                                                .defaultSuccessUrl("/", true)
                                                                .permitAll())
                                .logout(
                                                logout -> logout
                                                                .logoutSuccessUrl("/login?logout")
                                                                .permitAll());
                return http.build();
        }
}
