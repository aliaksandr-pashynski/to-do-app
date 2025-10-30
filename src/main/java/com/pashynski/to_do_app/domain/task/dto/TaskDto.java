package com.pashynski.to_do_app.domain.task.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;

public record TaskDto(
        BigInteger id,
        String name,
        String description,
        Instant createdAt,
        Instant updatedAt,
        String status,
        String priority,
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        LocalDate dueDate,
        String subjectId
) {
}