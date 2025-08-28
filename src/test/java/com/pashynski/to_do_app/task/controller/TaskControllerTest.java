package com.pashynski.to_do_app.task.controller;

import com.pashynski.to_do_app.security.jwt.UserWithToken;
import com.pashynski.to_do_app.task.model.TaskDto;
import com.pashynski.to_do_app.task.model.TaskFilters;
import com.pashynski.to_do_app.task.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.math.BigInteger;
import java.time.Instant;
import java.util.Collections;
import java.util.Date;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    @Test
    @WithMockUser
    public void listTasks_ShouldReturnTaskListView() throws Exception {
        TaskDto taskDto = new TaskDto(
                "Name",
                "Description",
                new Date(),
                new Date(),
                "done",
                "high",
                Instant.now()
        );
        Page<TaskDto> page = new PageImpl<>(Collections.singletonList(taskDto));

        UserWithToken principal = new UserWithToken("name", "password", AuthorityUtils.createAuthorityList("ROLE_ADMIN"),
                BigInteger.valueOf(1), null);
        when(taskService.getAllTasks(any(UserWithToken.class), any(TaskFilters.class), any(Pageable.class))).thenReturn(page);

        mockMvc.perform(MockMvcRequestBuilders.get("/task/list").with(user(principal)))
                .andExpect(status().isOk())
                .andExpect(view().name("task/list_tasks"))
                .andExpect(model().attribute("tasksData", page));
    }
}