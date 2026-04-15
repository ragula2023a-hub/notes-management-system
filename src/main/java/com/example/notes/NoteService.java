package com.example.notes;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class NoteService {
    private final Map<Integer, Note> notes = new LinkedHashMap<>();
    private int nextId = 1;

    public synchronized Note createNote(String title, String content) {
        validate(title, content);
        Note note = new Note(nextId++, title, content);
        notes.put(note.getId(), note);
        return note;
    }

    public synchronized List<Note> getAllNotes() {
        return new ArrayList<>(notes.values());
    }

    public synchronized Note getNoteById(int id) {
        return notes.get(id);
    }

    public synchronized Note updateNote(int id, String title, String content) {
        validate(title, content);
        Note existing = notes.get(id);
        if (existing == null) {
            return null;
        }
        existing.setTitle(title);
        existing.setContent(content);
        return existing;
    }

    public synchronized boolean deleteNote(int id) {
        return notes.remove(id) != null;
    }

    private void validate(String title, String content) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Content cannot be empty");
        }
    }
}
