package com.example.aidocqa.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
@RequiredArgsConstructor
@Slf4j
public class WhisperTranscriptionService {

    @Value("${whisper.api-key}")
    private String apiKey;

    private final OkHttpClient client =
            new OkHttpClient();

    public String transcribe(String filePath)
            throws IOException {

        File audioFile = new File(filePath);

        RequestBody requestBody =
                new MultipartBody.Builder()
                        .setType(MultipartBody.FORM)
                        .addFormDataPart(
                                "file",
                                audioFile.getName(),
                                RequestBody.create(
                                        audioFile,
                                        MediaType.parse("audio/mpeg")
                                )
                        )
                        .addFormDataPart(
                                "model",
                                "whisper-1"
                        )
                        .build();

        Request request =
                new Request.Builder()
                        .url("https://api.openai.com/v1/audio/transcriptions")
                        .header(
                                "Authorization",
                                "Bearer " + apiKey
                        )
                        .post(requestBody)
                        .build();

        try (Response response =
                     client.newCall(request).execute()) {

            if (!response.isSuccessful()) {

                throw new RuntimeException(
                        "Whisper API Error"
                );
            }

            String responseBody =
                    response.body().string();

            JSONObject json =
                    new JSONObject(responseBody);

            return json.getString("text");
        }
    }
}