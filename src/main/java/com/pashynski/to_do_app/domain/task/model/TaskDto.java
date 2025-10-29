package com.pashynski.to_do_app.domain.task.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Date;

public record TaskDto(
        BigInteger id,
        String name,
        String description,
        Date createdAt,
        Date updatedAt,
        String status,
        String priority,
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        LocalDate dueDate,
        String subjectId
) {
}