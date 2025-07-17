package com.pashynski.to_do_app.security.jwt;

import com.pashynski.to_do_app.jwt_token.service.DeactivateTokenService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DeactivateTokenLogoutHandler implements LogoutHandler {

    private final DeactivateTokenService deactivateTokenService;

    private final JwtTokenDeserializer deserializer;

    @Override
    public void logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
        if (request.getCookies() != null) {
            Cookie tokenCookie = Arrays.stream(request.getCookies())
                    .filter(cookie -> "auth-token".equals(cookie.getName()))
                    .findFirst()
                    .orElse(null);
            if (tokenCookie != null) {
                JwtToken jwtToken = deserializer.apply(tokenCookie.getValue());
                if (jwtToken != null && jwtToken.id() != null) {
                    deactivateTokenService.saveToken(UUID.fromString(jwtToken.id()));
                }
            }
        }
    }
}