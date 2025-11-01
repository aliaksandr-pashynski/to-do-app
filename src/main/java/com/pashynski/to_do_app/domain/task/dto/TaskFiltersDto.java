package com.pashynski.to_do_app.domain.task.dto;

import com.pashynski.to_do_app.domain.task.entity.TaskPriority;
import com.pashynski.to_do_app.domain.task.entity.TaskStatus;

import java.time.LocalDate;
import java.util.List;


public record TaskFiltersDto(
        List<TaskStatus> status,
        List<TaskPriority> priority,
        LocalDate createdAtFrom,
        LocalDate createdAtTo,
        LocalDate dueDateFrom,
        LocalDate dueDateTo
) {
}