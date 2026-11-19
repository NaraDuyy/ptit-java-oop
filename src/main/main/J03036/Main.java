package J03036;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder out = new StringBuilder();
        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            String[] s = new String[n];
            for (int i = 0; i < n; i++) {
                s[i] = sc.next();
            }
            int len = s[0].length();
            long best = -1;
            for (int r = 0; r < len; r++) {
                String target = rotate(s[0], r);
                long total = 0;
                boolean ok = true;
                for (int i = 0; i < n && ok; i++) {
                    int found = -1;
                    for (int k = 0; k < len; k++) {
                        if (rotate(s[i], k).equals(target)) {
                            found = k;
                            break;
                        }
                    }
                    if (found < 0) {
                        ok = false;
                    } else {
                        total += found;
                    }
                }
                if (ok && (best < 0 || total < best)) {
                    best = total;
                }
            }
            out.append(best).append('\n');
        }
        System.out.print(out);
    }

    static String rotate(String str, int k) {
        return str.substring(k) + str.substring(0, k);
    }
}
