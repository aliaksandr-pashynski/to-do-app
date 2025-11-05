package com.pashynski.to_do_app.domain.task.mapper;

import com.pashynski.to_do_app.domain.comment.mapper.CommentMapper;
import com.pashynski.to_do_app.domain.task.dto.CreateTaskDto;
import com.pashynski.to_do_app.domain.task.dto.TaskDto;
import com.pashynski.to_do_app.domain.task.dto.TaskUpdateDto;
import com.pashynski.to_do_app.domain.task.dto.TaskWithCommentsDto;
import com.pashynski.to_do_app.domain.task.entity.TaskEntity;
import com.pashynski.to_do_app.domain.task.entity.TaskPriority;
import com.pashynski.to_do_app.domain.task.entity.TaskStatus;
import org.mapstruct.*;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = {DateMapper.class, CommentMapper.class}
)
public interface TaskMapper {

    TaskDto entityToDto(TaskEntity entity);

    TaskWithCommentsDto entityToWithCommentsDto(TaskEntity entity);

    TaskEntity dtoToEntity(CreateTaskDto dto);

    void updateTaskFromDto(TaskUpdateDto updateDto, @MappingTarget TaskEntity task);

    @ValueMapping(source = "not_started", target = "Not started")
    @ValueMapping(source = "in_progress", target = "In progress")
    @ValueMapping(source = "blocked", target = "Blocked")
    @ValueMapping(source = "completed", target = "Completed")
    @ValueMapping(source = "archived", target = "Archived")
    String statusToCustomString(TaskStatus status);

    @ValueMapping(source = "low", target = "Low")
    @ValueMapping(source = "medium", target = "Medium")
    @ValueMapping(source = "high", target = "High")
    @ValueMapping(source = "critical", target = "Critical")
    String priorityToCustomString(TaskPriority status);
}