package com.pashynski.to_do_app.domain.task.dto;

import com.pashynski.to_do_app.domain.task.entity.TaskPriority;
import com.pashynski.to_do_app.domain.task.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record CreateTaskDto(
        @NotBlank
        String name,
        String description,
        TaskPriority taskPriority,
        TaskStatus taskStatus,
        LocalDate dueDate
) {
}