package com.pashynski.to_do_app.domain.comment.dto;

import java.math.BigInteger;

public record CreateCommentDto(
        BigInteger taskId,
        String content
) {
}