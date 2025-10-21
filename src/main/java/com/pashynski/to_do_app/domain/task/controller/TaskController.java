package com.pashynski.to_do_app.domain.task.controller;

import com.pashynski.to_do_app.domain.task.model.TaskDto;
import com.pashynski.to_do_app.domain.task.model.TaskFilters;
import com.pashynski.to_do_app.domain.task.request.CreateTaskRequest;
import com.pashynski.to_do_app.domain.task.request.UpdateTaskRequest;
import com.pashynski.to_do_app.domain.task.service.TaskService;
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
import java.util.List;

@Controller
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/task/create")
    public String createTaskForm(@ModelAttribute("taskData") CreateTaskRequest createTaskRequest) {
        return "task/create_task";
    }

    @PostMapping("/task/create")
    public String createTask(
            @Valid @ModelAttribute("taskData") CreateTaskRequest createTaskRequest,
            BindingResult bindingResult,
            @AuthenticationPrincipal OidcUser userDetails
    ) {
        if (bindingResult.hasErrors()) {
            return "task/create_task";
        }
        taskService.saveTask(createTaskRequest, userDetails);
        return "redirect:/task/list";
    }

    @GetMapping("/task/list")
    public String listTasks(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @ModelAttribute TaskFilters taskFilters,
            Model model,
            @AuthenticationPrincipal OidcUser userDetails
    ) {
        Pageable pageable = Pageable.ofSize(15).withPage(page - 1);
        Page<TaskDto> tasksData = taskService.getAllTasks(userDetails, taskFilters, pageable);
        model.addAttribute("tasksData", tasksData);
        return "task/list_tasks";
    }

    @GetMapping("/task/today")
    public String todayTasks(Model model, @AuthenticationPrincipal OidcUser userDetails) {
        List<TaskDto> tasksData = taskService.getTodayTasks(userDetails);
        model.addAttribute("tasksData", tasksData);
        return "task/today_tasks";
    }

    @GetMapping("/task/view/{taskId}")
    public String viewTask(
            Model model,
            @AuthenticationPrincipal OidcUser userDetails,
            @PathVariable(name = "taskId") BigInteger taskId
    ) {
        TaskDto task = taskService.getTaskById(userDetails, taskId);
        model.addAttribute("task", task);
        return "task/view_task";
    }

    @GetMapping("/task/edit/{taskId}")
    public String editTask(
            Model model,
            @AuthenticationPrincipal OidcUser userDetails,
            @PathVariable(name = "taskId") BigInteger taskId
    ) {
        if (!model.containsAttribute("task")) {
            TaskDto task = taskService.getTaskById(userDetails, taskId);
            model.addAttribute("taskId", taskId);
            model.addAttribute("task", task);
        }
        return "task/edit_task";
    }

    @PostMapping("/task/update/{taskId}")
    public String updateTask(
            @Valid @ModelAttribute("task") UpdateTaskRequest updateRequest,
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

    @GetMapping("/task/delete/{taskId}")
    public String deleteTask(
            @PathVariable(name = "taskId") BigInteger taskId,
            @AuthenticationPrincipal OidcUser userDetails
    ) {
        taskService.deleteTaskById(userDetails, taskId);
        return "redirect:/task/list";
    }
}