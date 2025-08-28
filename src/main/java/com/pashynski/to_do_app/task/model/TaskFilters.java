package com.pashynski.to_do_app.task.model;

import com.pashynski.to_do_app.task.entity.TaskPriority;
import com.pashynski.to_do_app.task.entity.TaskStatus;

import java.util.List;


public record TaskFilters(List<TaskStatus> status, List<TaskPriority> priority) {
}