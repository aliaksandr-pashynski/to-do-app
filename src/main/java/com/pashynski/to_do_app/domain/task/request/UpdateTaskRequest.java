package com.pashynski.to_do_app.domain.task.request;

import com.pashynski.to_do_app.domain.task.entity.TaskPriority;
import com.pashynski.to_do_app.domain.task.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record UpdateTaskRequest(
        @NotBlank String name,
        String description,
        TaskPriority priority,
        TaskStatus status,
        LocalDate dueDate
) {
}