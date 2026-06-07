package com.conociendo.authapi.config;

// =====================================================
// Archivo: SecurityConfig.java
// Proyecto: Conociendo.com - API REST Completa
// Descripcion: Configuracion de seguridad para todos los
//              modulos del servicio web REST
// Modulos: Autenticacion, Destinos, Reservas
// Evidencia: GA7-220501096-AA5-EV03
// Aprendiz: Nancy Mosquera
// =====================================================

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuracion de Spring Security para la API REST de Conociendo.com.
 *
 * Reglas de acceso definidas:
 * - /auth/**     → Publico (registro e inicio de sesion)
 * - /destinos/** → Publico (consulta de destinos turisticos)
 * - /reservas/** → Publico (gestion de reservas)
 * - Cualquier otra ruta requiere autenticacion
 *
 * Caracteristicas de seguridad:
 * - CSRF deshabilitado (no aplica en APIs REST)
 * - Sin sesiones HTTP (STATELESS - cada peticion es independiente)
 * - Contrasenas cifradas con BCrypt strength 12
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Define el algoritmo de cifrado de contrasenas BCrypt.
     * Strength 12 = 2^12 iteraciones (seguro y eficiente).
     * Usado para cifrar contrasenas al registrar usuarios.
     *
     * @return instancia del codificador BCrypt
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    /**
     * Configura las reglas de seguridad HTTP para todos los endpoints.
     *
     * @param http objeto de configuracion de seguridad HTTP
     * @return cadena de filtros de seguridad configurada
     * @throws Exception si ocurre un error en la configuracion
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {
        http
            // Deshabilitar CSRF: no aplica en APIs REST
            // Las APIs REST no usan formularios HTML ni cookies de sesion
            .csrf(csrf -> csrf.disable())

            // Configurar API sin estado (STATELESS)
            // Cada peticion HTTP es completamente independiente
            // No se crean ni usan sesiones en el servidor
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // Definir reglas de acceso por URL
            .authorizeHttpRequests(auth -> auth

                // Modulo de autenticacion - PUBLICO
                // Permite registro e inicio de sesion sin autenticacion previa
                .requestMatchers("/auth/**").permitAll()

                // Modulo de destinos turisticos - PUBLICO
                // Permite consultar, crear, editar y eliminar destinos
                .requestMatchers("/destinos/**").permitAll()

                // Modulo de reservas - PUBLICO
                // Permite crear y gestionar reservas turisticas
                .requestMatchers("/reservas/**").permitAll()

                // Cualquier otra ruta requiere autenticacion
                .anyRequest().authenticated()
            );

        return http.build();
    }
}