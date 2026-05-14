package com.example.aidocqa.repository;

import com.example.aidocqa.entity.Summary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SummaryRepository
        extends JpaRepository<Summary, UUID> {

    Optional<Summary> findByUploadedFileId(
            UUID fileId
    );
}