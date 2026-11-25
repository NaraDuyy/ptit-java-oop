package J03024;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int tc = 0; tc < t; tc++) {
            String s = sc.next();
            if (!s.matches("[1-9][0-9]*")) {
                System.out.println("INVALID");
                continue;
            }
            int even = 0;
            int odd = 0;
            for (int i = 0; i < s.length(); i++) {
                if ((s.charAt(i) - '0') % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
            }
            boolean lengthEven = s.length() % 2 == 0;
            boolean ok;
            if (lengthEven) {
                ok = even > odd;
            } else {
                ok = odd > even;
            }
            if (ok) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
