package J01018;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            String s = sc.next();
            int sum = 0;
            for (int j = 0; j < s.length(); j++) {
                sum += s.charAt(j) - '0';
            }
            boolean ok = sum % 10 == 0;
            for (int j = 0; j + 1 < s.length() && ok; j++) {
                if (Math.abs(s.charAt(j) - s.charAt(j + 1)) != 2) {
                    ok = false;
                }
            }
            if (ok) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
