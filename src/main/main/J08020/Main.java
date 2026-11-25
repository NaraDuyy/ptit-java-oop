package J08020;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    private static boolean laDayNgoacDung(String s) {
        Deque<Character> nganXep = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                nganXep.push(c);
            } else {
                if (nganXep.isEmpty()) {
                    return false;
                }
                char mo = nganXep.pop();
                if ((c == ')' && mo != '(') || (c == ']' && mo != '[') || (c == '}' && mo != '{')) {
                    return false;
                }
            }
        }
        return nganXep.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            String s = "";
            if (sc.hasNextLine()) {
                s = sc.nextLine().trim();
            }
            if (laDayNgoacDung(s)) {
                sb.append("YES");
            } else {
                sb.append("NO");
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
