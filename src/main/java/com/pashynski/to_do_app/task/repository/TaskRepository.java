package com.pashynski.to_do_app.task.repository;

import com.pashynski.to_do_app.task.entity.TaskEntity;
import com.pashynski.to_do_app.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, BigInteger> {

    List<TaskEntity> findAllByUser(UserEntity user);
}