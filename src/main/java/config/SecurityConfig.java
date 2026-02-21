package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disabled for simplicity during development
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/bus/list", "/css/**", "/js/**").permitAll() // Public pages
                .requestMatchers("/select/**", "/save/**").authenticated() // Booking requires login
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login") // Your custom login JSP
                .loginProcessingUrl("/doLogin")
                .defaultSuccessUrl("/bus/list", true)
                .permitAll()
            )
            .logout(logout -> logout.permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}