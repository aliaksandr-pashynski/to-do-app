package com.pashynski.to_do_app.task.repository;

import com.pashynski.to_do_app.task.entity.TaskEntity;
import com.pashynski.to_do_app.user.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, BigInteger> {

    Page<TaskEntity> findAllByUser(UserEntity user, Pageable pageable);
}