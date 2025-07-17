package com.pashynski.to_do_app.security.jwt;

import com.pashynski.to_do_app.jwt_token.repository.DeactivatedTokenRepository;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CookieAuthenticationConverter implements AuthenticationConverter {

    private final JwtTokenDeserializer deserializer;

    private final DeactivatedTokenRepository deactivatedTokenRepository;

    @Override
    public Authentication convert(HttpServletRequest request) {
        if (request.getCookies() != null) {
            Cookie tokenCookie = Arrays.stream(request.getCookies())
                    .filter(cookie -> "auth-token".equals(cookie.getName()))
                    .findFirst()
                    .orElse(null);
            if (tokenCookie != null) {
                JwtToken jwtToken = deserializer.apply(tokenCookie.getValue());
                if (jwtToken != null) {
                    if (deactivatedTokenRepository.findById(UUID.fromString(jwtToken.id())).isPresent()) {
                        return null;
                    }
                    return new PreAuthenticatedAuthenticationToken(jwtToken, tokenCookie.getValue());
                }
            }
        }
        return null;
    }
}