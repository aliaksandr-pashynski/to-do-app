package com.pashynski.to_do_app.domain.task.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;

@Data
public class TaskDto {
    BigInteger id;
    String name;
    String description;
    Instant createdAt;
    Instant updatedAt;
    String status;
    String priority;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    LocalDate dueDate;
    String subjectId;
    Boolean boardMember;
}