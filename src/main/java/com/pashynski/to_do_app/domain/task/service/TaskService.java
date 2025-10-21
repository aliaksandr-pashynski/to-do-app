package com.pashynski.to_do_app.domain.task.service;

import com.pashynski.to_do_app.domain.task.entity.TaskEntity;
import com.pashynski.to_do_app.domain.task.model.TaskDto;
import com.pashynski.to_do_app.domain.task.model.TaskFilters;
import com.pashynski.to_do_app.domain.task.repository.TaskRepository;
import com.pashynski.to_do_app.domain.task.request.CreateTaskRequest;
import com.pashynski.to_do_app.domain.task.request.UpdateTaskRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@Transactional
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskDto saveTask(CreateTaskRequest createTaskRequest, OidcUser userDetails) {
        TaskEntity taskEntity = new TaskEntity()
                .setName(createTaskRequest.getName())
                .setDescription(createTaskRequest.getDescription())
                .setPriority(createTaskRequest.getTaskPriority())
                .setStatus(createTaskRequest.getTaskStatus())
                .setSubjectId(UUID.fromString(userDetails.getSubject()))
                .setDueDate(createTaskRequest.getDueDate() != null ?
                        createTaskRequest.getDueDate().atStartOfDay(ZoneOffset.UTC).toInstant() : null);
        TaskEntity saved = taskRepository.saveAndFlush(taskEntity);
        return new TaskDto(
                saved.getId(),
                saved.getName(),
                saved.getDescription(),
                saved.getCreatedAt(),
                saved.getUpdatedAt(),
                saved.getStatus().name(),
                saved.getPriority().name(),
                saved.getDueDate() != null ? saved.getDueDate().atZone(ZoneOffset.UTC).toLocalDate() : null
        );
    }

    public TaskDto updateTask(BigInteger taskId, UpdateTaskRequest updateRequest) {
        Optional<TaskEntity> findResult = taskRepository.findById(taskId);
        if (findResult.isPresent()) {
            TaskEntity taskEntity = findResult.get();
            taskEntity.setName(updateRequest.name());
            taskEntity.setDescription(updateRequest.description());
            taskEntity.setStatus(updateRequest.status());
            taskEntity.setPriority(updateRequest.priority());
            taskEntity.setDueDate(updateRequest.dueDate() != null ?
                    updateRequest.dueDate().atStartOfDay(ZoneOffset.UTC).toInstant() : null);
            TaskEntity saved = taskRepository.save(taskEntity);
            return new TaskDto(
                    saved.getId(),
                    saved.getName(),
                    saved.getDescription(),
                    saved.getCreatedAt(),
                    saved.getUpdatedAt(),
                    saved.getStatus().name(),
                    saved.getPriority().name(),
                    saved.getDueDate() != null ? saved.getDueDate().atZone(ZoneOffset.UTC).toLocalDate() : null);
        } else {
            return null;
        }
    }

    public Page<TaskDto> getAllTasks(
            OidcUser userDetails,
            TaskFilters taskFilters,
            Pageable pageable
    ) {
        Page<TaskEntity> taskEntities = taskRepository.findAllBySubjectId(UUID.fromString(userDetails.getSubject()), taskFilters, pageable);
        return taskEntities
                .map(e -> new TaskDto(
                        e.getId(),
                        e.getName(),
                        e.getDescription(),
                        e.getCreatedAt(),
                        e.getUpdatedAt(),
                        e.getStatus().name(),
                        e.getPriority().name(),
                        e.getDueDate() != null ? e.getDueDate().atZone(ZoneOffset.UTC).toLocalDate() : null
                ));
    }

    public List<TaskDto> getTodayTasks(OidcUser userDetails) {
        List<TaskEntity> taskEntities = taskRepository.findTasksForToday(UUID.fromString(userDetails.getSubject()));
        return taskEntities.stream()
                .map(e -> new TaskDto(
                        e.getId(),
                        e.getName(),
                        e.getDescription(),
                        e.getCreatedAt(),
                        e.getUpdatedAt(),
                        e.getStatus().name(),
                        e.getPriority().name(),
                        e.getDueDate() != null ? e.getDueDate().atZone(ZoneOffset.UTC).toLocalDate() : null
                )).toList();
    }

    public TaskDto getTaskById(OidcUser userDetails, BigInteger taskId) {
        TaskEntity taskEntity = taskRepository.findByTaskIdAndSubjectId(UUID.fromString(userDetails.getSubject()), taskId);
        return new TaskDto(
                taskEntity.getId(),
                taskEntity.getName(),
                taskEntity.getDescription(),
                taskEntity.getCreatedAt(),
                taskEntity.getUpdatedAt(),
                taskEntity.getStatus().name(),
                taskEntity.getPriority().name(),
                taskEntity.getDueDate() != null ? taskEntity.getDueDate().atZone(ZoneOffset.UTC).toLocalDate() : null
        );
    }

    public void deleteTaskById(OidcUser userDetails, BigInteger taskId) {
        taskRepository.deleteByTaskIdAndSubjectId(UUID.fromString(userDetails.getSubject()), taskId);
    }
}