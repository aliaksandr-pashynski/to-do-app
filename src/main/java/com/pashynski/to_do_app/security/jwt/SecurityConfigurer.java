package com.pashynski.to_do_app.security.jwt;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.authentication.AuthenticationEntryPointFailureHandler;
import org.springframework.security.web.authentication.AuthenticationFilter;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationProvider;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SecurityConfigurer extends AbstractHttpConfigurer<SecurityConfigurer, HttpSecurity> {
    private final CookieAuthenticationConverter cookieConverter;

    private final CookieDetailsService cookieDetailsService;

    @Override
    public void configure(HttpSecurity builder) {
        AuthenticationManager authenticationManager = builder.getSharedObject(AuthenticationManager.class);
        AuthenticationFilter authenticationFilter = new AuthenticationFilter(authenticationManager, cookieConverter);

        authenticationFilter.setSuccessHandler((request, response, authentication) -> {
        });
        authenticationFilter.setFailureHandler(new AuthenticationEntryPointFailureHandler(new LoginUrlAuthenticationEntryPoint("/login")));
        builder.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);

        PreAuthenticatedAuthenticationProvider authenticationProvider = new PreAuthenticatedAuthenticationProvider();
        authenticationProvider.setPreAuthenticatedUserDetailsService(cookieDetailsService);
        builder.authenticationProvider(authenticationProvider);
    }
}