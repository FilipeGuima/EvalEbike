package be.kdg.evalebike.security;

import be.kdg.evalebike.domain.Role;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;

import java.util.Objects;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers("/", "/register", "/register/**", "/api/**").permitAll() // ✅ Allow all requests to /register
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/customer/**").hasRole("USER")
                        .requestMatchers("/technician/**").hasRole("TECHNICIAN")
                        .requestMatchers("/workshopowner/**").hasRole("WORKSHOP_OWNER")
                        .requestMatchers("/bikes/*/reports").permitAll()
                        .requestMatchers("/qr/bike/*").permitAll()
                        .requestMatchers("/public_report/**").permitAll()
                        .requestMatchers("/public/**").permitAll()
                        .requestMatchers("/css/**", "/webjars/**", "/js/**").permitAll()
                        .anyRequest().authenticated()) // Other requests need authentication

//                .csrf(AbstractHttpConfigurer::disable)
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

                        .failureHandler((req, resp, exception) -> {
                            String errorMessage;

                            if (exception instanceof BadCredentialsException) {
                                errorMessage = "Invalid username or password";
                            } else if (exception instanceof UsernameNotFoundException &&
                                    exception.getMessage().equals("User is not authorized")) {
                                errorMessage = "Your account is not yet approved by an admin.";
                            } else {
                                errorMessage = "Authentication failed: " + exception.getMessage();
                            }

                            req.getSession().setAttribute("errorMessage", errorMessage);
                            resp.sendRedirect("/login?error");
                        })
                        .permitAll())
                .exceptionHandling(handling -> handling
                        .accessDeniedHandler(accessDeniedHandler())) // Handle access denied errors
                .build();
    }


    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return (req, resp, accessDeniedException) -> {
            resp.sendRedirect("/access-denied"); // Redirect to a custom denied page
        };
    }



    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}