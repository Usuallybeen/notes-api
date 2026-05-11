package com.example.notes_api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NoteRequest {

    @NotBlank(message = "Title must not be blank.")
    private String title;

    private String content;
}
