package com.pashynski.to_do_app.task.repository;

import com.pashynski.to_do_app.domain.task.entity.TaskEntity;
import com.pashynski.to_do_app.domain.task.entity.TaskPriority;
import com.pashynski.to_do_app.domain.task.entity.TaskStatus;
import com.pashynski.to_do_app.domain.task.model.TaskFilters;
import com.pashynski.to_do_app.domain.task.repository.TaskRepository;
import com.pashynski.to_do_app.role.entity.RoleEntity;
import com.pashynski.to_do_app.role.repository.RoleRepository;
import com.pashynski.to_do_app.user.entity.UserEntity;
import com.pashynski.to_do_app.user.repository.UserRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigInteger;

@DataJpaTest
public class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @BeforeEach
    public void setUp() {
        RoleEntity role = roleRepository.findByName("app_user").orElseThrow();

        UserEntity user = new UserEntity()
                .setEmail("test@gmail.com")
                .setPassword("password")
                .setRole(role)
                .setIsEnabled(true);
        UserEntity savedUser = userRepository.save(user);

        TaskEntity taskEntity = new TaskEntity()
                .setName("Task name")
                .setDescription("Some text")
                .setStatus(TaskStatus.in_progress)
                .setUser(savedUser)
                .setPriority(TaskPriority.low);
        taskRepository.save(taskEntity);
    }

    @Test
    public void test() {
        UserEntity user = userRepository.findByEmail("test@gmail.com");
        Page<TaskEntity> tasksPage = taskRepository.findAllByUser(BigInteger.valueOf(1), new TaskFilters(null, null), Pageable.ofSize(10));
        Assertions.assertThat(tasksPage.getTotalElements()).isEqualTo(1);
    }
}