package com.example.notes.note.service;

import com.example.notes.exception.NotFoundException;
import com.example.notes.note.repository.NoteRepository;
import com.example.notes.note.dto.NoteCreateRequest;
import com.example.notes.note.dto.NoteResponse;
import com.example.notes.note.dto.NoteUpdateRequest;
import com.example.notes.note.model.Note;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Transactional
    public NoteResponse create(NoteCreateRequest req) {
        Instant now = Instant.now();
        Note saved = noteRepository.save(new Note(
                req.getTitle().trim(),
                req.getContent().trim(),
                now,
                now
        ));
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public NoteResponse get(long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Note with id=" + id + " not found"));
        return toResponse(note);
    }

    @Transactional
    public NoteResponse update(long id, NoteUpdateRequest req) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Note with id=" + id + " not found"));

        note.setTitle(req.getTitle().trim());
        note.setContent(req.getContent().trim());
        note.setUpdatedAt(Instant.now());

        return toResponse(note);
    }

    @Transactional
    public void delete(long id) {
        if (!noteRepository.existsById(id)) {
            throw new NotFoundException("Note with id=" + id + " not found");
        }
        noteRepository.deleteById(id);
    }

    private NoteResponse toResponse(Note note) {
        return new NoteResponse(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getCreatedAt(),
                note.getUpdatedAt()
        );
    }
}
