package com.pashynski.to_do_app.domain.task.dto;

import lombok.Data;

import java.util.List;

@Data
public class TaskBoardDto {
    private List<TaskDto> notStarted;
    private List<TaskDto> inProgress;
    private List<TaskDto> blocked;
    private List<TaskDto> completed;
}