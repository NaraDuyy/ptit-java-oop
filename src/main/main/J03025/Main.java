package J03025;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int tc = 0; tc < t; tc++) {
            String s = sc.next();
            int n = s.length();
            int mismatch = 0;
            for (int i = 0; i < n / 2; i++) {
                if (s.charAt(i) != s.charAt(n - 1 - i)) {
                    mismatch++;
                }
            }
            boolean ok;
            if (mismatch == 0) {
                ok = n % 2 == 1;
            } else {
                ok = mismatch == 1;
            }
            if (ok) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
