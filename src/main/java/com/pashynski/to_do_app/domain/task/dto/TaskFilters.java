package com.pashynski.to_do_app.domain.task.dto;

import com.pashynski.to_do_app.domain.task.entity.TaskPriority;
import com.pashynski.to_do_app.domain.task.entity.TaskStatus;

import java.util.List;


public record TaskFilters(
        List<TaskStatus> status,
        List<TaskPriority> priority) {
}