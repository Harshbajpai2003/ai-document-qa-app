package com.example.aidocqa.service;

import com.example.aidocqa.entity.Summary;
import com.example.aidocqa.entity.Transcript;
import com.example.aidocqa.entity.UploadedFile;
import com.example.aidocqa.repository.SummaryRepository;
import com.example.aidocqa.repository.TranscriptRepository;
import com.example.aidocqa.repository.UploadedFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SummaryService {

    private final UploadedFileRepository uploadedFileRepository;
    private final TranscriptRepository transcriptRepository;
    private final SummaryRepository summaryRepository;
    private final OpenAiService openAiService;

    @Cacheable(value = "summaries", key = "#fileId")
    public String generateSummary(UUID fileId) {

        UploadedFile file =
                uploadedFileRepository.findById(fileId)
                        .orElseThrow();

        Transcript transcript =
                transcriptRepository.findAll()
                        .stream()
                        .filter(t ->
                                t.getUploadedFile()
                                        .getId()
                                        .equals(file.getId()))
                        .findFirst()
                        .orElseThrow();

        String prompt =
                """
                Summarize the following content
                in bullet points:

                %s
                """.formatted(transcript.getContent());

        String summary =
                openAiService.generateResponse(prompt);

        Summary summaryEntity =
                Summary.builder()
                        .summaryText(summary)
                        .uploadedFile(file)
                        .build();

        summaryRepository.save(summaryEntity);

        return summary;
    }
}