package com.example.aidocqa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "timestamp_references")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class TimestampReference {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String topic;

    private Integer startSecond;

    private Integer endSecond;

    @ManyToOne
    private UploadedFile uploadedFile;
}