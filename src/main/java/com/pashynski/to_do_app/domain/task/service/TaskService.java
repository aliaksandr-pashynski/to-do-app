package com.pashynski.to_do_app.domain.task.service;

import com.pashynski.to_do_app.domain.comment.dto.CreateCommentDto;
import com.pashynski.to_do_app.domain.comment.dto.DeleteCommentDto;
import com.pashynski.to_do_app.domain.comment.entity.CommentEntity;
import com.pashynski.to_do_app.domain.comment.mapper.CommentMapper;
import com.pashynski.to_do_app.domain.comment.repository.CommentRepository;
import com.pashynski.to_do_app.domain.error.exception.TaskNotFoundException;
import com.pashynski.to_do_app.domain.task.dto.CreateTaskDto;
import com.pashynski.to_do_app.domain.task.dto.TaskDto;
import com.pashynski.to_do_app.domain.task.dto.TaskFiltersDto;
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
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@Transactional
@RequiredArgsConstructor
public class TaskService {

    private final TaskMapper taskMapper;

    private final CommentMapper commentMapper;

    private final CommentRepository commentRepository;

    private final TaskRepository taskRepository;

    public TaskDto saveTask(CreateTaskDto createTaskDto, OidcUser userDetails) {
        TaskEntity taskEntity = taskMapper.dtoToEntity(createTaskDto);
        taskEntity.setSubjectId(UUID.fromString(userDetails.getSubject()));
        TaskEntity saved = taskRepository.saveAndFlush(taskEntity);
        return taskMapper.entityToDto(saved);
    }

    public TaskDto updateTask(BigInteger taskId, UpdateTaskDto updateDto) {
        OidcUser principal = (OidcUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        TaskEntity taskToUpdate = taskRepository.findFirstById(taskId).orElseThrow(TaskNotFoundException::new);
        if (taskToUpdate.getSubjectId().equals(UUID.fromString(principal.getSubject()))) {
            taskMapper.updateTaskFromDto(updateDto, taskToUpdate);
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
            TaskFiltersDto taskFilters,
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


    public void addCommentToTask(CreateCommentDto createCommentDto) {
        OidcUser principal = (OidcUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        TaskEntity taskToUpdate = taskRepository.findFirstById(createCommentDto.taskId()).orElseThrow(TaskNotFoundException::new);
        if (taskToUpdate.getSubjectId().equals(UUID.fromString(principal.getSubject()))) {
            CommentEntity commentEntity = commentMapper.toEntity(createCommentDto);
            commentEntity.setTask(taskToUpdate);
            commentRepository.save(commentEntity);
        } else {
            throw new AccessDeniedException(
                    String.format("User %s doesn't have permission to add comments to task %s", principal.getSubject(), createCommentDto.taskId())
            );
        }
    }

    public void deleteTaskComment(DeleteCommentDto deleteCommentDto) {
        OidcUser principal = (OidcUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        TaskEntity taskToUpdate = taskRepository.findFirstById(deleteCommentDto.taskId()).orElseThrow(TaskNotFoundException::new);
        if (taskToUpdate.getSubjectId().equals(UUID.fromString(principal.getSubject()))) {
            commentRepository.deleteById(deleteCommentDto.commentId());
        } else {
            throw new AccessDeniedException(
                    String.format("User %s doesn't have permission to add comments to task %s", principal.getSubject(), deleteCommentDto.taskId())
            );
        }
    }
}