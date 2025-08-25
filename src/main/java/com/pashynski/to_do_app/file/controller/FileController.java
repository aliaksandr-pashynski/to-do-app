package com.pashynski.to_do_app.file.controller;

import com.pashynski.to_do_app.file.model.FileDto;
import com.pashynski.to_do_app.file.service.FileService;
import com.pashynski.to_do_app.security.jwt.UserWithToken;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigInteger;

@Controller
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload/profile")
    public String uploadProfileImage(
            @RequestParam("file") MultipartFile file,
            @AuthenticationPrincipal UserWithToken user
    ) throws IOException {
        fileService.saveFile(file, user);
        //todo handle errors
        return "user/profile";
    }

    @GetMapping("/profile/img/{id}")
    public ResponseEntity<byte[]> getProfileImage(@PathVariable BigInteger id) {
        FileDto file = fileService.getLatestProfileImage(id);
        if (file != null) {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(file.getMimeType()));
            headers.setContentLength(file.getFileSize());
            return new ResponseEntity<>(file.getImageData(), headers, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}