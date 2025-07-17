package com.pashynski.to_do_app.jwt_token.dto;

import java.time.Instant;
import java.util.UUID;

public record TokenDto(UUID id, Instant addedAt, Instant keepUntil) {
}