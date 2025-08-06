package com.pashynski.to_do_app.task.controller;

import com.pashynski.to_do_app.task.model.TaskDto;
import com.pashynski.to_do_app.task.request.CreateTaskRequest;
import com.pashynski.to_do_app.task.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/task/create")
    public String createTask(@ModelAttribute("taskData") CreateTaskRequest createTaskRequest) {
        return "task/create_task";
    }

    @PostMapping("/task/create")
    public String createTaskForm(
            @Valid @ModelAttribute("taskData") CreateTaskRequest createTaskRequest,
            BindingResult bindingResult,
            @AuthenticationPrincipal UserDetails userDetails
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
            Model model,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        Pageable pageable = Pageable.ofSize(15).withPage(page - 1);
        Page<TaskDto> tasksData = taskService.getAllTasks(userDetails, pageable);
        model.addAttribute("tasksData", tasksData);
        return "task/list_tasks";
    }
}