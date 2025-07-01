package com.pashynski.to_do_app.task.repository;

import com.pashynski.to_do_app.task.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, BigInteger> {
}