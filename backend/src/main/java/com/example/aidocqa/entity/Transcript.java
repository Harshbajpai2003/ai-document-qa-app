package com.example.aidocqa.entity;

import jakarta.persistence.*;

import lombok.*;

import java.util.UUID;

@Entity

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Transcript {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(columnDefinition = "TEXT")
    private String content;

    @OneToOne
    private UploadedFile uploadedFile;
}