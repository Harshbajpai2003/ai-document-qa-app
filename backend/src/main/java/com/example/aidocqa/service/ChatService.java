package com.example.aidocqa.service;

import com.example.aidocqa.dto.response.ChatResponse;
import com.example.aidocqa.entity.ChatMessage;
import com.example.aidocqa.entity.TimestampReference;
import com.example.aidocqa.entity.Transcript;
import com.example.aidocqa.entity.UploadedFile;
import com.example.aidocqa.repository.ChatMessageRepository;
import com.example.aidocqa.repository.TimestampReferenceRepository;
import com.example.aidocqa.repository.TranscriptRepository;
import com.example.aidocqa.repository.UploadedFileRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final TranscriptRepository transcriptRepository;

    private final UploadedFileRepository uploadedFileRepository;

    private final ChatMessageRepository chatMessageRepository;

    private final TimestampReferenceRepository timestampReferenceRepository;

    private final OpenAiService openAiService;

    public ChatResponse askQuestion(
            UUID fileId,
            String question
    ) {

        UploadedFile uploadedFile =
                uploadedFileRepository
                        .findById(fileId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Uploaded file not found"
                                )
                        );

        Transcript transcript =
                transcriptRepository
                        .findByUploadedFileId(
                                uploadedFile.getId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Transcript not found"
                                )
                        );

        String prompt =
                """
                You are an AI assistant.

                Answer ONLY using the transcript below.

                Transcript:
                %s

                Question:
                %s
                """
                .formatted(
                        transcript.getContent(),
                        question
                );

        String aiAnswer =
                openAiService.generateResponse(prompt);

        ChatMessage chatMessage =
                new ChatMessage();

        chatMessage.setQuestion(question);

        chatMessage.setAnswer(aiAnswer);

        chatMessage.setCreatedAt(
                LocalDateTime.now()
        );

        chatMessageRepository.save(chatMessage);

        TimestampReference timestampReference =
                timestampReferenceRepository
                        .findAll()
                        .stream()
                        .findFirst()
                        .orElse(null);

        ChatResponse response =
                new ChatResponse();

        response.setAnswer(aiAnswer);

        response.setStartSecond(
                timestampReference != null
                        ? timestampReference.getStartSecond()
                        : 0
        );

        response.setEndSecond(
                timestampReference != null
                        ? timestampReference.getEndSecond()
                        : 0
        );

        return response;
    }
}