package J03023;

import java.util.Scanner;

public class Main {
    private static int value(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int tc = 0; tc < t; tc++) {
            String s = sc.next();
            int total = 0;
            for (int i = 0; i < s.length(); i++) {
                int cur = value(s.charAt(i));
                int next = 0;
                if (i + 1 < s.length()) {
                    next = value(s.charAt(i + 1));
                }
                if (cur < next) {
                    total -= cur;
                } else {
                    total += cur;
                }
            }
            System.out.println(total);
        }
    }
}
