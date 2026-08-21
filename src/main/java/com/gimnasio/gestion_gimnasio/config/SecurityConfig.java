package com.gimnasio.gestion_gimnasio.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // NOTA: se deshabilita CSRF para simplificar el curso; si el profesor lo exige,
                // hay que agregar el token oculto en cada formulario Thymeleaf y quitar esta línea.
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/css/**", "/js/**", "/webjars/**").permitAll()
                        // Solo el Admin gestiona usuarios, membresias, inscripciones y pagos.
                        .requestMatchers("/usuarios/**", "/membresias/**", "/inscripciones/**", "/pagos/**").hasRole("ADMIN")
                        // El Cliente SI puede ver el listado de productos/categorias/entrenadores (solo lectura)...
                        .requestMatchers(HttpMethod.GET, "/productos", "/categorias", "/entrenadores").authenticated()
                        // ...pero crear/editar/eliminar en esos modulos es exclusivo del Admin.
                        .requestMatchers("/productos/**", "/categorias/**", "/entrenadores/**").hasRole("ADMIN")
                        // Cada Cliente ve unicamente su propia membresia (filtrado por su usuario en el controller).
                        .requestMatchers("/mi-membresia").authenticated()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/productos", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }
}
