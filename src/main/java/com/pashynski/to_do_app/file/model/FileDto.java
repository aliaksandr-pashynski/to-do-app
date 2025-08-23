package com.pashynski.to_do_app.file.model;

import lombok.Data;

import java.time.Instant;

@Data
public class FileDto {
    private String name;
    private byte[] imageData;
    private String mimeType;
    private Long fileSize;
    private Instant createdAt;
}