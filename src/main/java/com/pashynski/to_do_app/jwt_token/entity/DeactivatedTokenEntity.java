package com.pashynski.to_do_app.jwt_token.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Entity
@Data
@Table(name = "deactivated_tokens")
public class DeactivatedTokenEntity {
    @Id
    private UUID id;

    @Column(name = "added_at", nullable = false, updatable = false)
    @CreationTimestamp
    private Instant addedAt;

    @Column(name = "keep_until", nullable = false)
    private Instant keepUntil;

    @PrePersist
    public void insertKeepUntil() {
        if (this.keepUntil == null) {
            this.keepUntil = Instant.now().plus(30, ChronoUnit.DAYS);
        }
    }
}