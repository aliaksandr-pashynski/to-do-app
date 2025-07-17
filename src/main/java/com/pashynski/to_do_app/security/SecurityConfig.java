package com.pashynski.to_do_app.security;

import com.pashynski.to_do_app.security.jwt.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(provider);
    }

    @Bean
    public JwtTokenDeserializer tokenDeserializer(@Value("${jwt.secret}") String secret) {
        return new JwtTokenDeserializer(secret);
    }

    @Bean
    public JwtTokenSerializer tokenSerializer(@Value("${jwt.secret}") String secret) {
        return new JwtTokenSerializer(secret);
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            JwtTokenSerializer tokenSerializer,
            SecurityConfigurer securityConfigurer,
            DeactivateTokenLogoutHandler logoutHandler
    ) throws Exception {
        return http
                .formLogin(
                        configurer -> configurer
                                .loginPage("/login")
                                .usernameParameter("email")
                                .loginProcessingUrl("/login")
                                .defaultSuccessUrl("/task/list", true)
                                .failureUrl("/login?error")
                )
                .csrf(csrf -> csrf.csrfTokenRepository(new CookieCsrfTokenRepository())
                        .csrfTokenRequestHandler(new CsrfTokenRequestAttributeHandler())
                        .sessionAuthenticationStrategy((authentication, request, response) -> {
                        }))
                .authorizeHttpRequests(
                        authorize -> authorize
                                .requestMatchers("/public/**", "/login", "/register", "/welcome").permitAll()
                                .anyRequest().authenticated()
                )
                .exceptionHandling(configurer -> configurer
                        .authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint("/login")))
                .sessionManagement(configurer -> configurer
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                        .addSessionAuthenticationStrategy(new TokenCookieAuthenticationStrategy(new JwtTokenFactory(),
                                tokenSerializer))
                ).logout(configurer -> configurer
                        .addLogoutHandler(logoutHandler)
                        .deleteCookies("auth-token")
                        .logoutSuccessUrl("/welcome")
                )
                .with(securityConfigurer, Customizer.withDefaults())
                .build();
    }
}