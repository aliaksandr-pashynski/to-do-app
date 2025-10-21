package com.pashynski.to_do_app.domain.task.repository;

import com.pashynski.to_do_app.domain.task.entity.TaskEntity;
import com.pashynski.to_do_app.domain.task.model.TaskFilters;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, BigInteger> {

    @Query("""
            SELECT t FROM TaskEntity t
            WHERE t.subjectId = :subjectId
            AND (:#{#filters.status} IS NULL OR t.status IN :#{#filters.status})
            AND (:#{#filters.priority} IS NULL OR t.priority IN :#{#filters.priority})
            """
    )
    Page<TaskEntity> findAllBySubjectId(UUID subjectId, TaskFilters filters, Pageable pageable);

    @Query("""
            SELECT t FROM TaskEntity t
            WHERE (t.status = 'in_progress' OR t.dueDate = CURRENT_DATE)
            AND t.subjectId = :subjectId
            """)
    List<TaskEntity> findTasksForToday(UUID subjectId);

    @Query("""
            SELECT t FROM TaskEntity t
            WHERE t.subjectId = :subjectId
            AND t.id = :taskId
            """
    )
    TaskEntity findByTaskIdAndSubjectId(UUID subjectId, BigInteger taskId);

    @Modifying
    @Query("""
            DELETE FROM TaskEntity t
            WHERE t.subjectId = :subjectId
            AND t.id = :taskId
            """
    )
    void deleteByTaskIdAndSubjectId(UUID subjectId, BigInteger taskId);
}