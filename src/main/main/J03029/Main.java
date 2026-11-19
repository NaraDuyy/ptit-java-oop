package J03029;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringBuilder cur = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            for (char c : line.toCharArray()) {
                if (c == '.' || c == '!' || c == '?') {
                    flush(cur, c, out);
                } else {
                    cur.append(c);
                }
            }
            flush(cur, '.', out);
        }
        System.out.print(out);
    }

    static void flush(StringBuilder cur, char end, StringBuilder out) {
        String body = cur.toString().trim();
        cur.setLength(0);
        if (body.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String w : body.split("\\s+")) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(w.toLowerCase(Locale.ROOT));
        }
        sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));
        out.append(sb).append(end).append('\n');
    }
}
