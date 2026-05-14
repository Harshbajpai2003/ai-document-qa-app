package com.example.aidocqa.service;

import com.example.aidocqa.entity.TimestampReference;
import com.example.aidocqa.entity.UploadedFile;
import com.example.aidocqa.repository.TimestampReferenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TimestampService {

    private final TimestampReferenceRepository repository;

    public void saveTimestamp(
            UploadedFile file,
            String topic,
            Integer start,
            Integer end) {

        TimestampReference timestamp =
                TimestampReference.builder()
                        .uploadedFile(file)
                        .topic(topic)
                        .startSecond(start)
                        .endSecond(end)
                        .build();

        repository.save(timestamp);
    }
}