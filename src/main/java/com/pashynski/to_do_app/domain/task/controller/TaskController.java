package com.pashynski.to_do_app.domain.task.controller;

import com.pashynski.to_do_app.domain.error.exception.TaskNotFoundException;
import com.pashynski.to_do_app.domain.task.dto.*;
import com.pashynski.to_do_app.domain.task.service.TaskService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigInteger;

@Controller
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/task/create")
    public String createTaskForm(@ModelAttribute("taskData") CreateTaskDto createTaskDto) {
        return "task/create_task";
    }

    @PostMapping("/task/create")
    public String createTask(
            @Valid @ModelAttribute("taskData") CreateTaskDto createTaskDto,
            BindingResult bindingResult,
            @AuthenticationPrincipal OidcUser userDetails
    ) {
        if (bindingResult.hasErrors()) {
            return "task/create_task";
        }
        taskService.saveTask(createTaskDto, userDetails);
        return "redirect:/task/list";
    }

    @GetMapping("/task/list")
    public String listTasks(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @ModelAttribute TaskFiltersDto taskFilters,
            Model model,
            @AuthenticationPrincipal OidcUser userDetails
    ) {
        Pageable pageable = Pageable.ofSize(5).withPage(page - 1);
        Page<TaskDto> tasksData = taskService.getAllTasks(userDetails, taskFilters, pageable);
        model.addAttribute("tasksData", tasksData);
        return "task/list_tasks";
    }

    @GetMapping("/task/board")
    public String tasksBoard(Model model, @AuthenticationPrincipal OidcUser userDetails) {
        TaskBoardDto onBoardTasks = taskService.getOnBoardTasks(userDetails);
        model.addAttribute("tasksData", onBoardTasks);
        return "task/board";
    }

    @GetMapping("/task/view/{taskId}")
    public String viewTask(
            Model model,
            @PathVariable(name = "taskId") BigInteger taskId
    ) {
        TaskWithCommentsDto task = taskService.getTaskById(taskId).orElseThrow(TaskNotFoundException::new);
        model.addAttribute("task", task);
        return "task/view_task";
    }

    @GetMapping("/task/edit/{taskId}")
    public String editTask(
            Model model,
            @PathVariable(name = "taskId") BigInteger taskId
    ) {
        if (!model.containsAttribute("task")) {
            TaskWithCommentsDto task = taskService.getTaskById(taskId).orElseThrow(TaskNotFoundException::new);
            model.addAttribute("taskId", taskId);
            model.addAttribute("task", task);
        }
        return "task/edit_task";
    }

    @PostMapping("/task/update/{taskId}")
    public String updateTask(
            @Valid @ModelAttribute("task") TaskUpdateDto updateRequest,
            BindingResult bindingResult,
            @PathVariable(name = "taskId") BigInteger taskId,
            RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.task", bindingResult);
            redirectAttributes.addFlashAttribute("task", updateRequest);
            return "redirect:/task/edit/{taskId}";
        }
        taskService.updateTask(taskId, updateRequest);
        return "redirect:/task/view/{taskId}";
    }

    @PostMapping("/task/delete")
    public String deleteTask(
            @ModelAttribute TaskDeleteDto taskDeleteDto
    ) {
        taskService.deleteById(taskDeleteDto.taskId());
        return "redirect:/task/list";
    }

    @PostMapping("/task/board/update")
    public String updateBoardMember(
            HttpServletRequest request,
            @ModelAttribute TaskUpdateBoardDto taskUpdateBoardDto
    ) {
        taskService.updateBoardMember(taskUpdateBoardDto);
        return "redirect:" + request.getHeader("Referer");
    }

    @PostMapping("/task/status/update")
    public String updateStatus(
            @ModelAttribute TaskUpdateStatusDto taskUpdateStatusDto
    ) {
        taskService.updateStatus(taskUpdateStatusDto);
        return "redirect:/task/board";
    }
}