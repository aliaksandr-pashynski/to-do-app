package com.pashynski.to_do_app.security.jwt;

import java.math.BigInteger;
import java.time.Instant;
import java.util.List;

public record JwtToken(
        String id,
        BigInteger userId,
        String subject,
        List<String> authorities,
        Instant createdAt,
        Instant expiresAt
) {
}