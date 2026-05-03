package com.example.notes.note.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class NoteUpdateRequest {

    @NotBlank(message = "title must not be blank")
    @Size(max = 200, message = "title must be <= 200 characters")
    private String title;

    @NotBlank(message = "content must not be blank")
    @Size(max = 4000, message = "content must be <= 4000 characters")
    private String content;

    public NoteUpdateRequest() {}

    public String getTitle() { return title; }
    public String getContent() { return content; }

    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }
}
