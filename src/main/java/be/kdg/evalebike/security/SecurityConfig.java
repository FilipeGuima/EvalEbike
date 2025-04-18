package be.kdg.evalebike.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Objects;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers("/", "/register", "/register/**", "/api/**").permitAll() // ✅ Allow all requests to /register
                        .requestMatchers("/css/**", "/webjars/**", "/js/**").permitAll()
                        .anyRequest().authenticated()) // Other requests need authentication
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(login -> login.loginPage("/login")
                        .successHandler((req, resp, auth) -> {
                            var userDetails = (UserDetailsImpl) auth.getPrincipal();
                            System.out.println(userDetails);
                            switch (userDetails.getRole()){
                                case ADMIN -> resp.sendRedirect("/admin");
                                case TECHNICIAN -> resp.sendRedirect("/technician/bikes");
                                case USER -> resp.sendRedirect("/customer");
                                case WORKSHOP_OWNER -> resp.sendRedirect("/workshopowner");
                                default -> throw new IllegalArgumentException("Invalid role: " + userDetails.getRole());
                            }
                        })
                        .permitAll())
                .build();
    }



    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}