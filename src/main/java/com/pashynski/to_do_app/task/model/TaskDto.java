package com.pashynski.to_do_app.task.model;

import java.math.BigInteger;
import java.time.Instant;
import java.util.Date;

public record TaskDto(
        BigInteger id,
        String name,
        String description,
        Date createdAt,
        Date updatedAt,
        String status,
        String priority,
        Instant dueDate
) {
}