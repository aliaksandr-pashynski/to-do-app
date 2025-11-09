package com.pashynski.to_do_app.domain.task.entity;

import com.pashynski.to_do_app.domain.comment.entity.CommentEntity;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.dialect.PostgreSQLEnumJdbcType;
import org.hibernate.type.SqlTypes;

import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name = "tasks")
@NamedEntityGraph(
        name = "Task.withComments",
        attributeNodes = @NamedAttributeNode("comments")
)
public class TaskEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "task_seq_generator")
    @SequenceGenerator(name = "task_seq_generator", sequenceName = "task_id_seq", allocationSize = 1)
    @Column(updatable = false, insertable = false)
    private BigInteger id;

    @Column(nullable = false)
    private String name;

    private String description;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, insertable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;

    @Column(name = "sub_id", nullable = false)
    private UUID subjectId;

    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @JdbcType(PostgreSQLEnumJdbcType.class)
    @Column(nullable = false)
    private TaskStatus status = TaskStatus.not_started;

    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @JdbcType(PostgreSQLEnumJdbcType.class)
    @Column(nullable = false)
    private TaskPriority priority = TaskPriority.medium;

    @Column(name = "due_date")
    private Instant dueDate;

    @OneToMany(mappedBy = "task", orphanRemoval = true)
    private List<CommentEntity> comments;

    @Column(name = "board_member", nullable = false)
    private Boolean boardMember = false;
}