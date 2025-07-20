package com.pashynski.to_do_app.task.service;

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

import java.util.List;

import static java.util.stream.Collectors.toList;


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
                .setUser(userEntity);
        TaskEntity saved = taskRepository.saveAndFlush(taskEntity);
        return new TaskDto(
                saved.getName(),
                saved.getDescription(),
                saved.getCreatedAt(),
                saved.getUpdatedAt(),
                saved.getStatus().name(),
                saved.getPriority().name()
        );
    }

    public List<TaskDto> getAllTasks(UserDetails userDetails) {
        UserEntity userEntity = userRepository.findByEmail(userDetails.getUsername());
        List<TaskEntity> taskEntities = taskRepository.findAllByUser(userEntity);
        return taskEntities
                .stream()
                .map(e -> new TaskDto(
                        e.getName(),
                        e.getDescription(),
                        e.getCreatedAt(),
                        e.getUpdatedAt(),
                        e.getStatus().name(),
                        e.getPriority().name()
                ))
                .collect(toList());
    }

    public Page<TaskDto> getAllTasks(UserDetails userDetails, Pageable pageable) {
        UserEntity userEntity = userRepository.findByEmail(userDetails.getUsername());
        Page<TaskEntity> taskEntities = taskRepository.findAllByUser(userEntity, pageable);
        return taskEntities
                .map(e -> new TaskDto(
                        e.getName(),
                        e.getDescription(),
                        e.getCreatedAt(),
                        e.getUpdatedAt(),
                        e.getStatus().name(),
                        e.getPriority().name()
                ));
    }
}