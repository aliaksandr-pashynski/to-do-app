package com.pashynski.to_do_app.security.jwt;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.security.web.authentication.session.SessionAuthenticationStrategy;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class TokenCookieAuthenticationStrategy implements SessionAuthenticationStrategy {

    private final JwtTokenFactory tokenFactory;

    private final JwtTokenSerializer serializer;

    public TokenCookieAuthenticationStrategy(JwtTokenFactory tokenFactory, JwtTokenSerializer serializer) {
        this.tokenFactory = tokenFactory;
        this.serializer = serializer;
    }

    @Override
    public void onAuthentication(Authentication authentication, HttpServletRequest request, HttpServletResponse response) throws SessionAuthenticationException {
        if (authentication instanceof UsernamePasswordAuthenticationToken) {
            JwtToken jwtToken = tokenFactory.apply(authentication);
            String serializedToken = serializer.apply(jwtToken);
            if (serializedToken == null) {
                throw new SessionAuthenticationException("Failed to serialize token");
            }
            Cookie cookie = new Cookie("auth-token", serializedToken);
            cookie.setPath("/");
            cookie.setSecure(true);
            cookie.setHttpOnly(true);
            cookie.setMaxAge((int) ChronoUnit.SECONDS.between(Instant.now(), jwtToken.expiresAt()));

            response.addCookie(cookie);
        }
    }
}