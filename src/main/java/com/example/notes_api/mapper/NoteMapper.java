package com.example.notes_api.mapper;

import com.example.notes_api.dto.NoteRequest;
import com.example.notes_api.dto.NoteResponse;
import com.example.notes_api.model.Note;

public class NoteMapper {

    public static NoteResponse toResponse(Note note) {
        NoteResponse response = new NoteResponse();
        response.setId(note.getId());
        response.setTitle(note.getTitle());
        response.setContent(note.getContent());
        response.setCreatedAt(note.getCreatedAt());
        response.setUpdatedAt(note.getUpdatedAt());
        return response;
    }

    public static Note toEntity(NoteRequest request) {
        Note note = Note.builder()
            .title(request.getTitle())
            .content(request.getContent())
            .build();
        return note;
    }
}
