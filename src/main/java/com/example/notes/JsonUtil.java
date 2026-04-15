package com.example.notes;

import java.util.List;

public class JsonUtil {
    public static String noteToJson(Note note) {
        if (note == null) {
            return "{}";
        }
        return "{\"id\":" + note.getId() + ",\"title\":\"" + escape(note.getTitle()) + "\",\"content\":\"" + escape(note.getContent()) + "\"}";
    }

    public static String notesToJson(List<Note> notes) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < notes.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(noteToJson(notes.get(i)));
        }
        sb.append("]");
        return sb.toString();
    }

    public static String[] parseTitleAndContent(String json) {
        String title = extract(json, "title");
        String content = extract(json, "content");
        return new String[]{title, content};
    }

    private static String extract(String json, String key) {
        String pattern = "\"" + key + "\"";
        int keyIndex = json.indexOf(pattern);
        if (keyIndex == -1) {
            return "";
        }
        int colonIndex = json.indexOf(':', keyIndex);
        int firstQuote = json.indexOf('"', colonIndex + 1);
        int secondQuote = json.indexOf('"', firstQuote + 1);
        if (colonIndex == -1 || firstQuote == -1 || secondQuote == -1) {
            return "";
        }
        return json.substring(firstQuote + 1, secondQuote);
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
