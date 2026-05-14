package com.example.aidocqa.service;

import com.example.aidocqa.entity.UploadedFile;
import com.example.aidocqa.entity.User;
import com.example.aidocqa.repository.UploadedFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileStorageService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final UploadedFileRepository uploadedFileRepository;

    public UploadedFile storeFile(
            MultipartFile file,
            User user) throws IOException {

        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String uniqueFileName =
                UUID.randomUUID() + "_" + file.getOriginalFilename();

        Path filePath =
                uploadPath.resolve(uniqueFileName);

        Files.copy(
                file.getInputStream(),
                filePath,
                StandardCopyOption.REPLACE_EXISTING
        );

        UploadedFile uploadedFile =
                UploadedFile.builder()
                        .fileName(file.getOriginalFilename())
                        .fileType(file.getContentType())
                        .filePath(filePath.toString())
                        .uploadedAt(LocalDateTime.now())
                        .user(user)
                        .build();

        return uploadedFileRepository.save(uploadedFile);
    }
}