package com.example.notes_api.dto;

import java.time.Instant;
import lombok.Data;

@Data
public class NoteResponse {

    private Long id;
    private String title;
    private String content;
    private Instant createdAt;
    private Instant updatedAt;
}
