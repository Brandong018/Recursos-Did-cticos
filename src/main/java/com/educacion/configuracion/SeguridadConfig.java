package com.educacion.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SeguridadConfig {

    @Bean
    public SecurityFilterChain filtro(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // 1. IMPORTANTE: Deshabilitamos CSRF para que el login manual no rebote
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/css/**", "/login", "/js/**", "/h2-console/**").permitAll() // Agregué h2-console
                .requestMatchers("/recursos/borrar/**", "/recursos/estadisticas").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/recursos", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            // Esto es para que puedas ver la consola de H2 si la usas
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin())); 
            
        return http.build();
    }

    @Bean
public UserDetailsService usuarios() {
    PasswordEncoder encoder = cifrador();
    UserDetails admin = User.builder()
        .username("admin")
        .password(encoder.encode("admin123")) 
        .roles("ADMIN")
        .build();

    UserDetails docente = User.builder()
        .username("docente")
        .password(encoder.encode("docente123"))
        .roles("USER")
        .build();

    return new InMemoryUserDetailsManager(admin, docente);
}

@Bean
public PasswordEncoder cifrador() {
    return new BCryptPasswordEncoder();
}
}