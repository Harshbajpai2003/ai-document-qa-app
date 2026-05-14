package com.example.aidocqa.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatResponse {

    private String answer;

    private Integer startSecond;

    private Integer endSecond;
}