package com.example.notes;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class NotesHandler implements HttpHandler {
    private final NoteService noteService;

    public NotesHandler(NoteService noteService) {
        this.noteService = noteService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try {
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();

            if ("/api/notes".equals(path)) {
                handleCollection(exchange, method);
                return;
            }

            if (path.startsWith("/api/notes/")) {
                int id = Integer.parseInt(path.substring("/api/notes/".length()));
                handleSingle(exchange, method, id);
                return;
            }

            send(exchange, 404, "{\"message\":\"Not Found\"}");
        } catch (IllegalArgumentException e) {
            send(exchange, 400, "{\"message\":\"" + e.getMessage() + "\"}");
        } catch (Exception e) {
            send(exchange, 500, "{\"message\":\"Internal Server Error\"}");
        }
    }

    private void handleCollection(HttpExchange exchange, String method) throws IOException {
        if ("GET".equalsIgnoreCase(method)) {
            send(exchange, 200, JsonUtil.notesToJson(noteService.getAllNotes()));
        } else if ("POST".equalsIgnoreCase(method)) {
            String body = readBody(exchange);
            String[] values = JsonUtil.parseTitleAndContent(body);
            Note created = noteService.createNote(values[0], values[1]);
            send(exchange, 201, JsonUtil.noteToJson(created));
        } else {
            send(exchange, 405, "{\"message\":\"Method Not Allowed\"}");
        }
    }

    private void handleSingle(HttpExchange exchange, String method, int id) throws IOException {
        if ("GET".equalsIgnoreCase(method)) {
            Note note = noteService.getNoteById(id);
            if (note == null) {
                send(exchange, 404, "{\"message\":\"Note not found\"}");
            } else {
                send(exchange, 200, JsonUtil.noteToJson(note));
            }
        } else if ("PUT".equalsIgnoreCase(method)) {
            String body = readBody(exchange);
            String[] values = JsonUtil.parseTitleAndContent(body);
            Note updated = noteService.updateNote(id, values[0], values[1]);
            if (updated == null) {
                send(exchange, 404, "{\"message\":\"Note not found\"}");
            } else {
                send(exchange, 200, JsonUtil.noteToJson(updated));
            }
        } else if ("DELETE".equalsIgnoreCase(method)) {
            boolean deleted = noteService.deleteNote(id);
            if (deleted) {
                send(exchange, 200, "{\"message\":\"Note deleted successfully\"}");
            } else {
                send(exchange, 404, "{\"message\":\"Note not found\"}");
            }
        } else {
            send(exchange, 405, "{\"message\":\"Method Not Allowed\"}");
        }
    }

    private String readBody(HttpExchange exchange) throws IOException {
        try (InputStream input = exchange.getRequestBody()) {
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private void send(HttpExchange exchange, int statusCode, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        byte[] data = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, data.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(data);
        }
    }
}
