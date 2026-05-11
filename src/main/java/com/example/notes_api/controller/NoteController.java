package com.example.notes_api.controller;

import com.example.notes_api.dto.NoteRequest;
import com.example.notes_api.dto.NoteResponse;
import com.example.notes_api.service.NoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @ApiResponses(
        {
            @ApiResponse(responseCode = "201", description = "Note created"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
        }
    )
    @Operation(summary = "Creates a note", description = "Returns created note")
    @PostMapping
    public ResponseEntity<NoteResponse> create(@Valid @RequestBody NoteRequest request) {
        NoteResponse response = noteService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @ApiResponses({ @ApiResponse(responseCode = "200", description = "Notes found") })
    @Operation(summary = "Get all notes")
    @GetMapping
    public ResponseEntity<List<NoteResponse>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(noteService.findAll());
    }

    @ApiResponses(
        {
            @ApiResponse(responseCode = "200", description = "Note found"),
            @ApiResponse(responseCode = "404", description = "Note not found"),
        }
    )
    @Operation(summary = "Get a note by ID", description = "Returns founded note")
    @GetMapping("/{id}")
    public ResponseEntity<NoteResponse> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(noteService.findById(id));
    }

    @ApiResponses(
        {
            @ApiResponse(responseCode = "200", description = "Note updated"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
            @ApiResponse(responseCode = "404", description = "Note not found"),
        }
    )
    @Operation(summary = "Updates a note by ID", description = "Returns updated note")
    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> update(@Valid @RequestBody NoteRequest request, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(noteService.update(request, id));
    }

    @ApiResponses(
        {
            @ApiResponse(responseCode = "200", description = "Note Deleted"),
            @ApiResponse(responseCode = "404", description = "Note not found"),
        }
    )
    @Operation(summary = "Delete a note by ID", description = "Returns deleted note")
    @DeleteMapping("/{id}")
    public ResponseEntity<NoteResponse> deleteById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(noteService.deleteById(id));
    }
}
