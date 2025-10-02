package com.pashynski.to_do_app.domain.task.request;

import com.pashynski.to_do_app.domain.task.entity.TaskPriority;
import com.pashynski.to_do_app.domain.task.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateTaskRequest {
    @NotBlank
    private String name;
    private String description;
    private TaskPriority taskPriority;
    private TaskStatus taskStatus;
    private LocalDate dueDate;
}