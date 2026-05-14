package com.example.aidocqa.controller;

import com.example.aidocqa.dto.request.ChatRequest;
import com.example.aidocqa.dto.response.ChatResponse;
import com.example.aidocqa.service.ChatService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class ChatController {

    private final ChatService chatService;

    @PostMapping("/ask")
    public ChatResponse askQuestion(
            @Valid
            @RequestBody
            ChatRequest request
    ) {

        return chatService.askQuestion(
                request.getFileId(),
                request.getQuestion()
        );
    }
}