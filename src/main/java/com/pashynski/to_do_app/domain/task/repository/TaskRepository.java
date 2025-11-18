package com.pashynski.to_do_app.domain.task.repository;

import com.pashynski.to_do_app.domain.task.dto.TaskFiltersDto;
import com.pashynski.to_do_app.domain.task.entity.TaskEntity;
import com.pashynski.to_do_app.domain.task.entity.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, BigInteger> {

    @Query("""
             SELECT t FROM TaskEntity t
             WHERE t.subjectId = :subjectId
             AND (:#{#filters.status} IS NULL OR t.status IN :#{#filters.status})
             AND (:#{#filters.priority} IS NULL OR t.priority IN :#{#filters.priority})
             AND (:#{#filters.createdAtFrom == null} = true OR CAST(t.createdAt AS LocalDate) >= :#{#filters.createdAtFrom})
             AND (:#{#filters.createdAtTo == null} = true OR CAST(t.createdAt AS LocalDate) <= :#{#filters.createdAtTo})
             AND (:#{#filters.dueDateFrom == null} = true OR CAST(t.dueDate AS LocalDate) >= :#{#filters.dueDateFrom})
             AND (:#{#filters.dueDateTo == null} = true OR CAST(t.dueDate AS LocalDate) <= :#{#filters.dueDateTo})
             ORDER BY t.createdAt DESC
            """
    )
    Page<TaskEntity> findAllBySubjectId(UUID subjectId, TaskFiltersDto filters, Pageable pageable);

    @Query("SELECT t FROM TaskEntity t WHERE t.boardMember = true AND t.subjectId = :subjectId")
    List<TaskEntity> findTasksOnBoard(UUID subjectId);

    @EntityGraph(value = "Task.withComments", type = EntityGraph.EntityGraphType.FETCH)
    Optional<TaskEntity> findFirstById(BigInteger taskId);

    @Modifying
    @Query("UPDATE TaskEntity t SET t.boardMember = ?2 WHERE t.id = ?1")
    int updateBoardMember(BigInteger id, boolean boardMember);

    @Modifying
    @Query("UPDATE TaskEntity t SET t.status = ?2 WHERE t.id = ?1")
    int updateStatus(BigInteger id, TaskStatus status);
}