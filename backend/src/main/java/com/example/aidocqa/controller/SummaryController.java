package com.example.aidocqa.controller;

import com.example.aidocqa.dto.request.SummaryRequest;
import com.example.aidocqa.dto.response.SummaryResponse;
import com.example.aidocqa.service.SummaryService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/summary")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class SummaryController {

    private final SummaryService summaryService;

    @PostMapping("/generate")
    public SummaryResponse generateSummary(
            @Valid
            @RequestBody
            SummaryRequest request
    ) {

        String summary =
                summaryService.generateSummary(
                        request.getFileId()
                );

        return SummaryResponse.builder()
                .summary(summary)
                .build();
    }
}