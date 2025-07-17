package com.pashynski.to_do_app.jwt_token.repository;

import com.pashynski.to_do_app.jwt_token.entity.DeactivatedTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface DeactivatedTokenRepository extends JpaRepository<DeactivatedTokenEntity, UUID> {
}