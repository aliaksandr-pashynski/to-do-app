package com.pashynski.to_do_app.domain.task.dto;

import java.math.BigInteger;

public record TaskUpdateBoardDto(
        BigInteger taskId,
        Boolean isBoardMember
) {
}