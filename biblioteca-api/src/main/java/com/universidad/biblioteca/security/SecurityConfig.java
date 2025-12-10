// ===== Archivo: SecurityConfig.java =====
// Ubicación: src/main/java/com/universidad/biblioteca/security/SecurityConfig.java

package com.universidad.biblioteca.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    /**
     * Filtro de autenticación JWT
     */
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter();
    }

    /**
     * Proveedor de autenticación DAO
     */
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    /**
     * Administrador de autenticación
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    /**
     * Codificador de contraseñas BCrypt
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configuración de seguridad HTTP
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setContentType("application/json");
                            response.setStatus(401);
                            response.getWriter().write("{\"error\": \"No autorizado\"}");
                        })
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // ========== PÚBLICOS ==========
                        .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/auth/register").permitAll()

                        // ========== LIBROS - GET (PÚBLICO) ==========
                        .requestMatchers(HttpMethod.GET, "/api/libros").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/libros/{id}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/libros/disponibles").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/libros/buscar/titulo").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/libros/buscar/autor").permitAll()

                        // ========== LIBROS - CREAR/EDITAR/ELIMINAR (ADMIN) ==========
                        .requestMatchers(HttpMethod.POST, "/api/libros").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/libros/{id}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/libros/{id}").hasRole("ADMIN")

                        // ========== PRÉSTAMOS - PATRONES MÁS ESPECÍFICOS PRIMERO ==========
                        // Patrones específicos ADMIN
                        .requestMatchers(HttpMethod.PUT, "/api/prestamos/devolver/{id}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/prestamos/vencidos").hasRole("ADMIN")

                        // Patrones específicos AUTENTICADO
                        .requestMatchers(HttpMethod.GET, "/api/prestamos/usuario/{usuarioId}/activos").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/prestamos/usuario/{usuarioId}/historial").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/prestamos/usuario/{usuarioId}").authenticated()

                        // Patrones generales
                        .requestMatchers(HttpMethod.POST, "/api/prestamos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/prestamos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/prestamos/{id}").authenticated()

                        // ========== USUARIOS - MÁS ESPECÍFICOS PRIMERO ==========
                        .requestMatchers(HttpMethod.GET, "/api/usuarios/email/{email}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/usuarios/cedula/{cedula}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/usuarios/{id}/activar").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/usuarios/{id}").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/usuarios/{id}").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/usuarios/{id}").authenticated()

                        // ========== RESTO REQUIERE AUTENTICACIÓN ==========
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}