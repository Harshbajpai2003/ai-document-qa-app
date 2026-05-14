package com.example.aidocqa.service;

import dev.langchain4j.model.openai.OpenAiChatModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OpenAiService {

    private final OpenAiChatModel chatModel;

    public String generateResponse(String prompt) {

        return chatModel.generate(prompt);
    }
}