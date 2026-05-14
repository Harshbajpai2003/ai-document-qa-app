package com.example.aidocqa.controller;

import com.example.aidocqa.dto.response.FileUploadResponse;
import com.example.aidocqa.entity.Transcript;
import com.example.aidocqa.entity.UploadedFile;
import com.example.aidocqa.entity.User;
import com.example.aidocqa.repository.TranscriptRepository;
import com.example.aidocqa.repository.UserRepository;
import com.example.aidocqa.service.FileStorageService;
import com.example.aidocqa.service.PdfExtractionService;
import com.example.aidocqa.service.WhisperTranscriptionService;


import lombok.RequiredArgsConstructor;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class FileUploadController {

    private final FileStorageService fileStorageService;
    private final PdfExtractionService pdfExtractionService;
    private final WhisperTranscriptionService whisperTranscriptionService;
    private final TranscriptRepository transcriptRepository;
    private final UserRepository userRepository;

    @PostMapping("/upload")
    public ResponseEntity<FileUploadResponse> uploadFile(
            @RequestParam("file") MultipartFile file,
            Authentication authentication
    ) throws Exception {

       if (authentication == null) {

    throw new RuntimeException(
            "User not authenticated"
    );
}

User user = userRepository
        .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        UploadedFile uploadedFile =
                fileStorageService.storeFile(
                        file,
                        user
                );

        String extractedText;

        if ("application/pdf".equals(file.getContentType())) {

            extractedText =
                    pdfExtractionService.extractText(
                            uploadedFile.getFilePath()
                    );

        } else {

            extractedText =
                    whisperTranscriptionService.transcribe(
                            uploadedFile.getFilePath()
                    );
        }

        Transcript transcript =
                Transcript.builder()
                        .uploadedFile(uploadedFile)
                        .content(extractedText)
                        .build();

        transcriptRepository.save(transcript);

        FileUploadResponse response =
                FileUploadResponse.builder()
                        .fileId(uploadedFile.getId())
                        .fileName(uploadedFile.getFileName())
                        .fileType(uploadedFile.getFileType())
                        .message("File uploaded successfully")
                        .build();

        return ResponseEntity.ok(response);
    }
}