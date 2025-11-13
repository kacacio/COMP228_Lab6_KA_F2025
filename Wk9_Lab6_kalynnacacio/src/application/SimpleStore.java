package application;

import java.util.ArrayList;
import java.util.List;

public class SimpleStore {
    private static final List<String> rows = new ArrayList<>();

    public static void insert(String name, String email, String position, String comments) {
        String line = String.format("%d: %s | %s | %s | %s",
                rows.size() + 1, name, email, position, comments.replaceAll("\\s+", " "));
        rows.add(line);
        System.out.println("Stored: " + line);
    }

    public static String readAll() {
        if (rows.isEmpty()) return "(no records yet)";
        StringBuilder sb = new StringBuilder();
        for (String r : rows) sb.append(r).append("\n");
        return sb.toString();
    }
}
