package com.pashynski.to_do_app.domain.task.dto;

import com.pashynski.to_do_app.domain.task.entity.TaskStatus;

import java.math.BigInteger;

public record TaskUpdateStatusDto(
        BigInteger taskId,
        TaskStatus taskStatus
) {
}