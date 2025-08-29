package com.pashynski.to_do_app.task.repository;

import com.pashynski.to_do_app.task.entity.TaskEntity;
import com.pashynski.to_do_app.task.model.TaskFilters;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, BigInteger> {

    @Query(
            value = """
                    SELECT t FROM TaskEntity t
                    WHERE t.user.id = :userId
                    AND (:#{#filters.status} IS NULL OR t.status IN :#{#filters.status})
                    AND (:#{#filters.priority} IS NULL OR t.priority IN :#{#filters.priority})
                    """
    )
    Page<TaskEntity> findAllByUser(BigInteger userId, TaskFilters filters, Pageable pageable);

    @Query(value = """
            SELECT * FROM tasks
            WHERE (status = 'in_progress' OR due_date::date = CURRENT_DATE)
            AND user_id = :userId
            """, nativeQuery = true)
    List<TaskEntity> findTasksForToday(BigInteger userId);


    @Query(
            """
                    SELECT t FROM TaskEntity t
                    WHERE t.user.id = :userId
                    AND t.id = :taskId
                    """
    )
    TaskEntity findByTaskIdAndUserId(BigInteger userId, BigInteger taskId);
}