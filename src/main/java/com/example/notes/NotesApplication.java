package com.example.notes;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class NotesApplication {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        NoteService noteService = new NoteService();
        server.createContext("/api/notes", new NotesHandler(noteService));
        server.createContext("/api/notes/", new NotesHandler(noteService));
        server.setExecutor(null);
        server.start();
        System.out.println("Notes Management System is running on http://localhost:" + port + "/api/notes");
    }
}
