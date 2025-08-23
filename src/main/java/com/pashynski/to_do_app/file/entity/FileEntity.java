package com.pashynski.to_do_app.file.entity;

import com.pashynski.to_do_app.user.entity.UserEntity;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigInteger;
import java.time.Instant;

@Data
@Entity
@Table(name = "user_files")
public class FileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "files_id_seq_generator")
    @SequenceGenerator(name = "files_id_seq_generator", sequenceName = "files_id_seq", allocationSize = 1)
    private BigInteger id;

    @Column(nullable = false)
    private String name;

    @Column(name = "image_data", nullable = false)
    private byte[] imageData;

    @Column(name = "mime_type", nullable = false)
    private String mimeType;

    @Column(name = "file_size", nullable = false)
    private Long fileSize;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, insertable = false)
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;
}