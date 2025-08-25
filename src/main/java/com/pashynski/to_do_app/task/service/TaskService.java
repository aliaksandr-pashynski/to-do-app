package com.pashynski.to_do_app.task.service;

import com.pashynski.to_do_app.security.jwt.UserWithToken;
import com.pashynski.to_do_app.task.entity.TaskEntity;
import com.pashynski.to_do_app.task.model.TaskDto;
import com.pashynski.to_do_app.task.repository.TaskRepository;
import com.pashynski.to_do_app.task.request.CreateTaskRequest;
import com.pashynski.to_do_app.user.entity.UserEntity;
import com.pashynski.to_do_app.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneId;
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
                        createTaskRequest.getDueDate().atStartOfDay(ZoneId.of("UTC")).toInstant() : null);
        TaskEntity saved = taskRepository.saveAndFlush(taskEntity);
        return new TaskDto(
                saved.getName(),
                saved.getDescription(),
                saved.getCreatedAt(),
                saved.getUpdatedAt(),
                saved.getStatus().name(),
                saved.getPriority().name(),
                saved.getDueDate()
        );
    }

    public Page<TaskDto> getAllTasks(UserWithToken userDetails, Pageable pageable) {
        Optional<UserEntity> userEntity = userRepository.findById(userDetails.getUserId());
        if (userEntity.isPresent()) {
            Page<TaskEntity> taskEntities = taskRepository.findAllByUser(userEntity.get(), pageable);
            return taskEntities
                    .map(e -> new TaskDto(
                            e.getName(),
                            e.getDescription(),
                            e.getCreatedAt(),
                            e.getUpdatedAt(),
                            e.getStatus().name(),
                            e.getPriority().name(),
                            e.getDueDate()
                    ));
        }
        return Page.empty();
    }

    public List<TaskDto> getTodayTasks(UserWithToken userDetails) {
        List<TaskEntity> taskEntities = taskRepository.findTasksForToday(userDetails.getUserId());
        return taskEntities.stream()
                .map(e -> new TaskDto(
                        e.getName(),
                        e.getDescription(),
                        e.getCreatedAt(),
                        e.getUpdatedAt(),
                        e.getStatus().name(),
                        e.getPriority().name(),
                        e.getDueDate()
                )).toList();
    }
}