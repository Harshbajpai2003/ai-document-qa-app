package com.example.aidocqa.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.aidocqa.entity.Transcript;

public interface TranscriptRepository
        extends JpaRepository<Transcript, UUID> {

    Optional<Transcript> findByUploadedFileId(
            UUID uploadedFileId
    );
}