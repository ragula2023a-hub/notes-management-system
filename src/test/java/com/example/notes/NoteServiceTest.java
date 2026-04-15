package com.example.notes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NoteServiceTest {

    @Test
    void shouldCreateNoteSuccessfully() {
        NoteService service = new NoteService();
        Note note = service.createNote("Title 1", "Content 1");

        assertEquals(1, note.getId());
        assertEquals("Title 1", note.getTitle());
        assertEquals("Content 1", note.getContent());
    }

    @Test
    void shouldReturnAllNotes() {
        NoteService service = new NoteService();
        service.createNote("Title 1", "Content 1");
        service.createNote("Title 2", "Content 2");

        assertEquals(2, service.getAllNotes().size());
    }

    @Test
    void shouldGetNoteById() {
        NoteService service = new NoteService();
        Note note = service.createNote("Title 1", "Content 1");

        Note found = service.getNoteById(note.getId());
        assertNotNull(found);
        assertEquals("Title 1", found.getTitle());
    }

    @Test
    void shouldUpdateNoteSuccessfully() {
        NoteService service = new NoteService();
        Note note = service.createNote("Old", "Old Content");

        Note updated = service.updateNote(note.getId(), "New", "New Content");
        assertNotNull(updated);
        assertEquals("New", updated.getTitle());
        assertEquals("New Content", updated.getContent());
    }

    @Test
    void shouldDeleteNoteSuccessfully() {
        NoteService service = new NoteService();
        Note note = service.createNote("Title", "Content");

        assertTrue(service.deleteNote(note.getId()));
        assertNull(service.getNoteById(note.getId()));
    }

    @Test
    void shouldReturnNullWhenUpdatingMissingNote() {
        NoteService service = new NoteService();
        assertNull(service.updateNote(99, "Title", "Content"));
    }

    @Test
    void shouldReturnFalseWhenDeletingMissingNote() {
        NoteService service = new NoteService();
        assertFalse(service.deleteNote(99));
    }

    @Test
    void shouldThrowExceptionForEmptyTitle() {
        NoteService service = new NoteService();
        assertThrows(IllegalArgumentException.class, () -> service.createNote("", "Content"));
    }

    @Test
    void shouldThrowExceptionForEmptyContent() {
        NoteService service = new NoteService();
        assertThrows(IllegalArgumentException.class, () -> service.createNote("Title", ""));
    }
}
