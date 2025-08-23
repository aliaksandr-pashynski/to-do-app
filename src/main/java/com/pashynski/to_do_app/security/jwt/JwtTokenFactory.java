package com.pashynski.to_do_app.security.jwt;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;
import java.util.function.Function;

public class JwtTokenFactory implements Function<Authentication, JwtToken> {
    private final Duration tokenTtl;

    public JwtTokenFactory() {
        this.tokenTtl = Duration.ofHours(24);
    }

    public JwtTokenFactory(Duration tokenTtl) {
        this.tokenTtl = tokenTtl;
    }

    @Override
    public JwtToken apply(Authentication authentication) {
        Instant now = Instant.now();
        return new JwtToken(
                UUID.randomUUID().toString(),
                ((AppUser) authentication.getPrincipal()).getUserId(),
                authentication.getName(),
                authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList(),
                now,
                now.plus(this.tokenTtl)
        );
    }
}