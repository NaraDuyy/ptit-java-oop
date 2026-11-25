package J03026;

import java.util.Scanner;

public class Main {
    private static int longestMissing(String a, String b) {
        for (int len = a.length(); len >= 1; len--) {
            for (int i = 0; i + len <= a.length(); i++) {
                if (!b.contains(a.substring(i, i + len))) {
                    return len;
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int tc = 0; tc < t; tc++) {
            String a = sc.next();
            String b = sc.next();
            int ans = Math.max(longestMissing(a, b), longestMissing(b, a));
            if (ans == 0) {
                System.out.println(-1);
            } else {
                System.out.println(ans);
            }
        }
    }
}
