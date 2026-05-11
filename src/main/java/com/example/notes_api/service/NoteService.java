package com.example.notes_api.service;

import com.example.notes_api.dto.NoteRequest;
import com.example.notes_api.dto.NoteResponse;
import com.example.notes_api.exceptions.NoteNotFoundException;
import com.example.notes_api.mapper.NoteMapper;
import com.example.notes_api.model.Note;
import com.example.notes_api.repository.NoteRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Transactional
    public NoteResponse create(NoteRequest request) {
        Note note = NoteMapper.toEntity(request);
        Note saved = noteRepository.save(note);

        return NoteMapper.toResponse(saved);
    }

    public NoteResponse findById(Long id) {
        Note note = noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException(id));

        return NoteMapper.toResponse(note);
    }

    public List<NoteResponse> findAll() {
        return noteRepository.findAll().stream().map(NoteMapper::toResponse).toList();
    }

    public NoteResponse update(NoteRequest request, Long id) {
        Note noteToBeUpdated = noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException(id));
        noteToBeUpdated.setTitle(request.getTitle());
        noteToBeUpdated.setContent(request.getContent());
        Note updatedNote = noteRepository.save(noteToBeUpdated);
        return NoteMapper.toResponse(updatedNote);
    }

    public NoteResponse deleteById(Long id) {
        Note note = noteRepository.findById(id).orElseThrow(() -> new NoteNotFoundException(id));
        noteRepository.delete(note);

        return NoteMapper.toResponse(note);
    }
}
