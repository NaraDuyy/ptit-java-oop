package J03031;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            String s = sc.next();
            int k = sc.nextInt();
            boolean[] seen = new boolean[26];
            for (char c : s.toCharArray()) {
                if (c >= 'a' && c <= 'z') {
                    seen[c - 'a'] = true;
                }
            }
            int missing = 0;
            for (boolean b : seen) {
                if (!b) {
                    missing++;
                }
            }
            boolean ok = s.length() >= 26 && missing <= k;
            if (ok) {
                out.append("YES").append('\n');
            } else {
                out.append("NO").append('\n');
            }
        }
        System.out.print(out);
    }
}
