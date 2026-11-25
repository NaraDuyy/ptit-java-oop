package JKT015;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "";
        if (sc.hasNextLine()) {
            s = sc.nextLine();
        }
        StringBuilder sb = new StringBuilder();
        int pos = 0;
        for (char c : s.toCharArray()) {
            if (c == '-') {
                if (pos > 0) {
                    sb.deleteCharAt(pos - 1);
                    pos--;
                }
            } else if (c == '<') {
                if (pos > 0) {
                    pos--;
                }
            } else if (c == '>') {
                if (pos < sb.length()) {
                    pos++;
                }
            } else if (Character.isLetter(c)) {
                sb.insert(pos, c);
                pos++;
            }
        }
        System.out.println(sb);
    }
}
