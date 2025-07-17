package com.pashynski.to_do_app.jwt_token.service;

import com.pashynski.to_do_app.jwt_token.dto.TokenDto;
import com.pashynski.to_do_app.jwt_token.entity.DeactivatedTokenEntity;
import com.pashynski.to_do_app.jwt_token.repository.DeactivatedTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Transactional
@Service
@RequiredArgsConstructor
public class DeactivateTokenService {
    private final DeactivatedTokenRepository tokenRepository;

    public TokenDto saveToken(UUID tokenId) {
        DeactivatedTokenEntity entity = new DeactivatedTokenEntity();
        entity.setId(tokenId);
        DeactivatedTokenEntity savedEntity = tokenRepository.save(entity);
        return new TokenDto(savedEntity.getId(), savedEntity.getAddedAt(), savedEntity.getKeepUntil());
    }
}