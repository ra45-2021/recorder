package rs.ac.uns.ftn.db.jdbc.marketing.ui_handler;

import java.util.List;
import java.util.function.Function;

public class ConsoleTable {

    public static <T> void print(String title, String[] headers, List<T> rows, Function<T, String[]> mapper) {
        System.out.println();
        System.out.println("=== " + title + " ===");

        int cols = headers.length;
        int[] w = new int[cols];
        for (int i = 0; i < cols; i++) w[i] = headers[i].length();

        for (T r : rows) {
            String[] cells = mapper.apply(r);
            for (int i = 0; i < cols; i++) {
                String v = safe(cells[i]);
                if (v.length() > 60) v = v.substring(0, 57) + "...";
                w[i] = Math.max(w[i], v.length());
            }
        }

        line(w);
        row(w, headers);
        line(w);

        if (rows.isEmpty()) {
            System.out.println("(no data)");
        } else {
            for (T r : rows) {
                String[] cells = mapper.apply(r);
                for (int i = 0; i < cols; i++) {
                    if (cells[i] != null && cells[i].length() > 60) cells[i] = cells[i].substring(0, 57) + "...";
                }
                row(w, cells);
            }
        }

        line(w);
        System.out.println();
    }

    private static String safe(String s) { return s == null ? "" : s; }

    private static void line(int[] w) {
        StringBuilder sb = new StringBuilder();
        sb.append("+");
        for (int x : w) sb.append("-".repeat(x + 2)).append("+");
        System.out.println(sb);
    }

    private static void row(int[] w, String[] cells) {
        StringBuilder sb = new StringBuilder();
        sb.append("|");
        for (int i = 0; i < w.length; i++) {
            String v = safe(cells[i]);
            sb.append(" ").append(padRight(v, w[i])).append(" |");
        }
        System.out.println(sb);
    }

    private static String padRight(String s, int width) {
        if (s.length() >= width) return s;
        return s + " ".repeat(width - s.length());
    }
}
