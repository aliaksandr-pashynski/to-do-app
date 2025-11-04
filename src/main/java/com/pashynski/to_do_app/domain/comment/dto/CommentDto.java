package com.pashynski.to_do_app.domain.comment.dto;

import java.time.Instant;
import java.util.UUID;

public record CommentDto(
        UUID id,
        String content,
        Instant createdAt,
        Instant updatedAt
) {
}