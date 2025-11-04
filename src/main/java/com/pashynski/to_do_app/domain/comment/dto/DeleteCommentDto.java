package com.pashynski.to_do_app.domain.comment.dto;

import java.math.BigInteger;
import java.util.UUID;

public record DeleteCommentDto(
        UUID commentId,
        BigInteger taskId
) {
}