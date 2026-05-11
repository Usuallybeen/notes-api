package com.example.notes_api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.notes_api.dto.NoteRequest;
import com.example.notes_api.dto.NoteResponse;
import com.example.notes_api.exceptions.NoteNotFoundException;
import com.example.notes_api.model.Note;
import com.example.notes_api.repository.NoteRepository;
import com.example.notes_api.service.NoteService;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class NoteServiceTest {

    @Mock
    private NoteRepository noteRepository;

    @InjectMocks
    private NoteService noteService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createNote() {
        // given
        NoteRequest request = new NoteRequest();
        request.setTitle("TestTitle");
        request.setContent("TestContent");

        Note savedNote = Note.builder().id(1L).title("TestTitle").content("TestContent").build();

        when(noteRepository.save(any())).thenReturn(savedNote);

        // when
        NoteResponse response = noteService.create(request);

        // then
        verify(noteRepository).save(any());
        assertThat(response.getTitle()).isEqualTo("TestTitle");
    }

    @Test
    void findAll_shouldReturnListOfNoteResponses() {
        // given
        Note note = Note.builder().id(1L).title("Test note").content("Some content").build();

        when(noteRepository.findAll()).thenReturn(List.of(note));

        // when
        List<NoteResponse> result = noteService.findAll();

        // then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Test note");
    }

    @Test
    void findById_shouldThrowNotFoundException_whenNoteDoesNotExist() {
        // given
        when(noteRepository.findById(99L)).thenReturn(Optional.empty());

        // then
        assertThrows(NoteNotFoundException.class, () -> noteService.findById(99L));
    }

    @Test
    void updateNote_shouldReturnUpdatedNote() {
        // given
        NoteRequest request = new NoteRequest();
        request.setTitle("NewTitle");
        request.setContent("TestContent");

        Note note = Note.builder().id(1L).title("OldTitle").content("TestContent").build();
        Note updatedNote = Note.builder().id(1L).title("NewTitle").content("TestContent").build();

        when(noteRepository.findById(1L)).thenReturn(Optional.of(note));
        when(noteRepository.save(any())).thenReturn(updatedNote);

        // when
        NoteResponse response = noteService.update(request, 1L);

        // then
        assertThat(response.getTitle()).isEqualTo("NewTitle");
    }

    @Test
    void updateNote_shouldThrowNotFoundException_whenNoteDoesNotExist() {
        // given
        NoteRequest request = new NoteRequest();
        request.setTitle("NewTitle");
        request.setContent("TestContent");

        when(noteRepository.findById(99L)).thenReturn(Optional.empty());

        // then
        assertThrows(NoteNotFoundException.class, () -> noteService.update(request, 99L));
    }

    @Test
    void deleteNote_shouldReturnDeletedNote() {
        // given
        Note note = Note.builder().id(1L).title("TestTitle").content("TestContent").build();

        when(noteRepository.findById(1L)).thenReturn(Optional.of(note));

        // when
        NoteResponse response = noteService.deleteById(1L);

        // then
        verify(noteRepository).delete(any());
        assertThat(response.getTitle()).isEqualTo("TestTitle");
    }

    @Test
    void deleteNote_shouldThrowNotFoundException_whenNoteDoesNotExist() {
        // given
        when(noteRepository.findById(99L)).thenReturn(Optional.empty());

        // then
        assertThrows(NoteNotFoundException.class, () -> noteService.deleteById(99L));
    }
}
