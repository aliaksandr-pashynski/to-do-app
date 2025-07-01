package com.pashynski.to_do_app.task.service;

import com.pashynski.to_do_app.task.entity.TaskEntity;
import com.pashynski.to_do_app.task.model.TaskDto;
import com.pashynski.to_do_app.task.repository.TaskRepository;
import com.pashynski.to_do_app.task.request.CreateTaskRequest;
import com.pashynski.to_do_app.user.entity.UserEntity;
import com.pashynski.to_do_app.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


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
                .setUser(userEntity);
        TaskEntity saved = taskRepository.saveAndFlush(taskEntity);
        return new TaskDto(saved.getName(), saved.getDescription(), saved.getCreatedAt(), saved.getUpdatedAt());
    }
}