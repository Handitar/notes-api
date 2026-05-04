package com.example.notes.note.controller;

import com.example.notes.note.service.NoteService;
import com.example.notes.note.dto.NoteCreateRequest;
import com.example.notes.note.dto.NoteResponse;
import com.example.notes.note.dto.NoteUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NoteResponse create(@Valid @RequestBody NoteCreateRequest req) {
        return noteService.create(req);
    }

    @GetMapping("/{id}")
    public NoteResponse get(@PathVariable long id) {
        return noteService.get(id);
    }

    @PutMapping("/{id}")
    public NoteResponse update(@PathVariable long id, @Valid @RequestBody NoteUpdateRequest req) {
        return noteService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        noteService.delete(id);
    }
}
