package com.pashynski.to_do_app.domain.task.service;

import com.pashynski.to_do_app.domain.error.exception.TaskNotFoundException;
import com.pashynski.to_do_app.domain.task.dto.CreateTaskDto;
import com.pashynski.to_do_app.domain.task.dto.TaskDto;
import com.pashynski.to_do_app.domain.task.dto.TaskFilters;
import com.pashynski.to_do_app.domain.task.dto.UpdateTaskDto;
import com.pashynski.to_do_app.domain.task.entity.TaskEntity;
import com.pashynski.to_do_app.domain.task.mapper.TaskMapper;
import com.pashynski.to_do_app.domain.task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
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

    private final TaskMapper taskMapper;

    private final TaskRepository taskRepository;

    public TaskDto saveTask(CreateTaskDto createTaskDto, OidcUser userDetails) {
        TaskEntity taskEntity = new TaskEntity()
                .setName(createTaskDto.name())
                .setDescription(createTaskDto.description())
                .setPriority(createTaskDto.taskPriority())
                .setStatus(createTaskDto.taskStatus())
                .setSubjectId(UUID.fromString(userDetails.getSubject()))
                .setDueDate(createTaskDto.dueDate() != null ?
                        createTaskDto.dueDate().atStartOfDay(ZoneOffset.UTC).toInstant() : null);
        TaskEntity saved = taskRepository.saveAndFlush(taskEntity);
        return taskMapper.entityToDto(saved);
    }

    public TaskDto updateTask(BigInteger taskId, UpdateTaskDto updateRequest) {
        OidcUser principal = (OidcUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        TaskEntity taskToUpdate = taskRepository.findFirstById(taskId).orElseThrow(TaskNotFoundException::new);
        if (taskToUpdate.getSubjectId().equals(UUID.fromString(principal.getSubject()))) {
            taskToUpdate.setName(updateRequest.name());
            taskToUpdate.setDescription(updateRequest.description());
            taskToUpdate.setStatus(updateRequest.status());
            taskToUpdate.setPriority(updateRequest.priority());
            taskToUpdate.setDueDate(updateRequest.dueDate() != null ?
                    updateRequest.dueDate().atStartOfDay(ZoneOffset.UTC).toInstant() : null);
            TaskEntity saved = taskRepository.save(taskToUpdate);
            return taskMapper.entityToDto(saved);
        } else {
            throw new AccessDeniedException(
                    String.format("User %s doesn't have permission to delete task %s", principal.getSubject(), taskId)
            );
        }
    }

    public Page<TaskDto> getAllTasks(
            OidcUser userDetails,
            TaskFilters taskFilters,
            Pageable pageable
    ) {
        Page<TaskEntity> taskEntities = taskRepository.findAllBySubjectId(UUID.fromString(userDetails.getSubject()), taskFilters, pageable);
        return taskEntities.map(taskMapper::entityToDto);
    }

    public List<TaskDto> getTodayTasks(OidcUser userDetails) {
        List<TaskEntity> taskEntities = taskRepository.findTasksForToday(UUID.fromString(userDetails.getSubject()));
        return taskEntities.stream().map(taskMapper::entityToDto).toList();
    }

    @PostAuthorize("returnObject.isEmpty() || returnObject.get()?.subjectId == authentication.getPrincipal().getSubject()")
    public Optional<TaskDto> getTaskById(BigInteger taskId) {
        return taskRepository.findFirstById(taskId).map(taskMapper::entityToDto);
    }


    public void deleteById(BigInteger taskId) {
        OidcUser principal = (OidcUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        TaskEntity taskToDelete = taskRepository.findFirstById(taskId).orElseThrow(TaskNotFoundException::new);
        if (taskToDelete.getSubjectId().equals(UUID.fromString(principal.getSubject()))) {
            taskRepository.deleteById(taskId);
        } else {
            throw new AccessDeniedException(
                    String.format("User %s doesn't have permission to delete task %s", principal.getSubject(), taskId)
            );
        }
    }
}