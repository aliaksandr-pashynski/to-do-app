package com.pashynski.to_do_app.security.jwt;

import java.time.Instant;
import java.util.List;

public record JwtToken(String id, String subject, List<String> authorities, Instant createdAt, Instant expiresAt) {
}