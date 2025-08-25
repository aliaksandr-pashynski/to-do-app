package com.pashynski.to_do_app.file.service;

import com.pashynski.to_do_app.file.entity.FileEntity;
import com.pashynski.to_do_app.file.model.FileDto;
import com.pashynski.to_do_app.file.repository.FileRepository;
import com.pashynski.to_do_app.security.jwt.UserWithToken;
import com.pashynski.to_do_app.user.entity.UserEntity;
import com.pashynski.to_do_app.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigInteger;

@Service
@Transactional
@RequiredArgsConstructor
public class FileService {

    private final FileRepository fileRepository;

    private final UserRepository userRepository;

    public FileDto saveFile(MultipartFile file, UserWithToken user) throws IOException {
        UserEntity userEntity = userRepository.findById(user.getUserId()).orElse(null);
        FileEntity fileEntity = new FileEntity()
                .setName(file.getOriginalFilename())
                .setImageData(file.getBytes())
                .setMimeType(file.getContentType())
                .setFileSize(file.getSize())
                .setUser(userEntity);
        FileEntity savedFile = fileRepository.save(fileEntity);
        return new FileDto()
                .setName(savedFile.getName())
                .setFileSize(savedFile.getFileSize())
                .setCreatedAt(savedFile.getCreatedAt())
                .setMimeType(savedFile.getMimeType())
                .setImageData(savedFile.getImageData());
    }

    public FileDto getLatestProfileImage(BigInteger userId) {
        FileEntity fileEntity = fileRepository.findFirstByUserIdOrderByCreatedAtDesc(userId);
        return new FileDto()
                .setName(fileEntity.getName())
                .setFileSize(fileEntity.getFileSize())
                .setCreatedAt(fileEntity.getCreatedAt())
                .setMimeType(fileEntity.getMimeType())
                .setImageData(fileEntity.getImageData());
    }
}