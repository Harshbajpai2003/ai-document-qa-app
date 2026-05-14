package com.example.aidocqa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "summaries")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Summary {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Lob
    private String summaryText;

    @OneToOne
    private UploadedFile uploadedFile;
}