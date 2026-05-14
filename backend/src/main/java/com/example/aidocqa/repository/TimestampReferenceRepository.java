package com.example.aidocqa.repository;

import com.example.aidocqa.entity.TimestampReference;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TimestampReferenceRepository
        extends JpaRepository<TimestampReference, UUID> {

    List<TimestampReference>
    findByUploadedFileId(UUID fileId);
}