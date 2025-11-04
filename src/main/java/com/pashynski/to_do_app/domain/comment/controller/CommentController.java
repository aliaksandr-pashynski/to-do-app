package com.pashynski.to_do_app.domain.comment.controller;

import com.pashynski.to_do_app.domain.comment.dto.CreateCommentDto;
import com.pashynski.to_do_app.domain.comment.dto.DeleteCommentDto;
import com.pashynski.to_do_app.domain.task.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class CommentController {

    private final TaskService taskService;

    @PostMapping("/comment/create")
    public String commentCreate(
            @ModelAttribute CreateCommentDto createCommentDto,
            RedirectAttributes redirectAttributes) {
        taskService.addCommentToTask(createCommentDto);
        redirectAttributes.addAttribute("taskId", createCommentDto.taskId());
        return "redirect:/task/view/{taskId}";
    }

    @PostMapping("/comment/delete")
    public String commentDelete(
            @ModelAttribute DeleteCommentDto deleteCommentDto,
            RedirectAttributes redirectAttributes) {
        taskService.deleteTaskComment(deleteCommentDto);
        redirectAttributes.addAttribute("taskId", deleteCommentDto.taskId());
        return "redirect:/task/view/{taskId}";
    }
}