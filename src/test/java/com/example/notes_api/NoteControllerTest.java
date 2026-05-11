package com.example.notes_api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.example.notes_api.model.Note;
import com.example.notes_api.repository.NoteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class NoteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private NoteRepository noteRepository;

    @BeforeEach
    void setUp() {
        noteRepository.deleteAll();
    }

    @Test
    void createNote_shouldReturn201() throws Exception {
        mockMvc
            .perform(
                post("/notes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\": \"Test note\", \"content\": \"Some content\"}")
            )
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("Test note"))
            .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void createNote_validationFailed_shouldReturn400() throws Exception {
        mockMvc
            .perform(
                post("/notes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\": \"\", \"content\": \"Some content\"}")
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void findAllNotes_shouldReturn200() throws Exception {
        Note note = Note.builder().title("TestTitle").content("TestContent").build();
        noteRepository.save(note);

        mockMvc
            .perform(get("/notes"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].title").value("TestTitle"));
    }

    @Test
    void findNote_shouldReturn200() throws Exception {
        Note note = Note.builder().title("TestTitle").content("TestContent").build();
        Note savedNote = noteRepository.save(note);

        mockMvc
            .perform(get("/notes/{id}", savedNote.getId()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("TestTitle"))
            .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void findNote_nonExistingNote_shouldReturn404() throws Exception {
        mockMvc.perform(get("/notes/{id}", 1)).andExpect(status().isNotFound());
    }

    @Test
    void updateNote_shouldReturn200() throws Exception {
        Note note = Note.builder().title("TestTitle").content("TestContent").build();
        Note savedNote = noteRepository.save(note);

        mockMvc
            .perform(
                put("/notes/{id}", savedNote.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\": \"UpdatedTitle\", \"content\": \"UpdatedContent\"}")
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("UpdatedTitle"))
            .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void updateNote_validationFailed_shouldReturn400() throws Exception {
        mockMvc
            .perform(
                put("/notes/{id}", 1)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\": \"\", \"content\": \"UpdatedContent\"}")
            )
            .andExpect(status().isBadRequest());
    }

    @Test
    void updateNote_nonExistingNote_shouldReturn404() throws Exception {
        mockMvc
            .perform(
                put("/notes/{id}", 1)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"title\": \"UpdatedTitle\", \"content\": \"UpdatedContent\"}")
            )
            .andExpect(status().isNotFound());
    }

    @Test
    void deleteNote_shouldReturn200() throws Exception {
        Note note = Note.builder().title("TestTitle").content("TestContent").build();
        Note savedNote = noteRepository.save(note);

        mockMvc
            .perform(delete("/notes/{id}", savedNote.getId()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("TestTitle"))
            .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void deleteNote_nonExistingNote_shouldReturn404() throws Exception {
        mockMvc.perform(delete("/notes/{id}", 1)).andExpect(status().isNotFound());
    }
}
