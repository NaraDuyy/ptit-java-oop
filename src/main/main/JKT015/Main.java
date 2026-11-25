package JKT015;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) {
            s = "";
        }
        StringBuilder left = new StringBuilder();
        StringBuilder right = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '-') {
                if (left.length() > 0) {
                    left.setLength(left.length() - 1);
                }
            } else if (c == '<') {
                if (left.length() > 0) {
                    right.append(left.charAt(left.length() - 1));
                    left.setLength(left.length() - 1);
                }
            } else if (c == '>') {
                if (right.length() > 0) {
                    left.append(right.charAt(right.length() - 1));
                    right.setLength(right.length() - 1);
                }
            } else if (Character.isLetter(c)) {
                left.append(c);
            }
        }
        System.out.println(left.append(right.reverse()));
    }
}
