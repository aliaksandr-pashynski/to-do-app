package com.pashynski.to_do_app.file.repository;

import com.pashynski.to_do_app.file.entity.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface FileRepository extends JpaRepository<FileEntity, BigInteger> {

    FileEntity findFirstByUserIdOrderByCreatedAtDesc(BigInteger userId);
}