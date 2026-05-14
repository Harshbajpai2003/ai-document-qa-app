package com.example.aidocqa.repository;

import com.example.aidocqa.entity.UploadedFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UploadedFileRepository
        extends JpaRepository<UploadedFile, UUID> {

    List<UploadedFile> findByUserId(UUID userId);
}