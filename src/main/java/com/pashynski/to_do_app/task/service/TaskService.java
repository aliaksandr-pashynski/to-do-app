package com.pashynski.to_do_app.task.service;

import com.pashynski.to_do_app.security.jwt.UserWithToken;
import com.pashynski.to_do_app.task.entity.TaskEntity;
import com.pashynski.to_do_app.task.model.TaskDto;
import com.pashynski.to_do_app.task.model.TaskFilters;
import com.pashynski.to_do_app.task.repository.TaskRepository;
import com.pashynski.to_do_app.task.request.CreateTaskRequest;
import com.pashynski.to_do_app.task.request.UpdateTaskRequest;
import com.pashynski.to_do_app.user.entity.UserEntity;
import com.pashynski.to_do_app.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;


@Service
@Transactional
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    private final UserRepository userRepository;

    public TaskDto saveTask(CreateTaskRequest createTaskRequest, UserDetails userDetails) {
        UserEntity userEntity = userRepository.findByEmail(userDetails.getUsername());
        TaskEntity taskEntity = new TaskEntity()
                .setName(createTaskRequest.getName())
                .setDescription(createTaskRequest.getDescription())
                .setPriority(createTaskRequest.getTaskPriority())
                .setStatus(createTaskRequest.getTaskStatus())
                .setUser(userEntity)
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

    public TaskDto updateTask(BigInteger taskId, UpdateTaskRequest updateRequest, UserDetails userDetails) {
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
            UserWithToken userDetails,
            TaskFilters taskFilters,
            Pageable pageable
    ) {
        Page<TaskEntity> taskEntities = taskRepository.findAllByUser(userDetails.getUserId(), taskFilters, pageable);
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

    public List<TaskDto> getTodayTasks(UserWithToken userDetails) {
        List<TaskEntity> taskEntities = taskRepository.findTasksForToday(userDetails.getUserId());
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

    public TaskDto getTaskById(UserWithToken userDetails, BigInteger taskId) {
        TaskEntity taskEntity = taskRepository.findByTaskIdAndUserId(userDetails.getUserId(), taskId);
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
}