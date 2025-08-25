package com.pashynski.to_do_app.task.request;

import com.pashynski.to_do_app.task.entity.TaskPriority;
import com.pashynski.to_do_app.task.entity.TaskStatus;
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