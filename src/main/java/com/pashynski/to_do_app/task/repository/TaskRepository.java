package com.pashynski.to_do_app.task.repository;

import com.pashynski.to_do_app.task.entity.TaskEntity;
import com.pashynski.to_do_app.user.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, BigInteger> {

    Page<TaskEntity> findAllByUser(UserEntity user, Pageable pageable);

    @Query(value = """
            SELECT * FROM tasks 
            WHERE (status = 'in_progress' OR due_date::date = CURRENT_DATE)
            AND user_id = :userId
            """, nativeQuery = true)
    List<TaskEntity> findTasksForToday(BigInteger userId);
}