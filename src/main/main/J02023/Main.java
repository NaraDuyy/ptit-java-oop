package J02023;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = sc.nextInt();
        if (s < 1 || s > 9 * n) {
            System.out.println("-1 -1");
            return;
        }
        StringBuilder min = new StringBuilder();
        StringBuilder max = new StringBuilder();
        int rem = s;
        for (int i = 0; i < n; i++) {
            int start;
            if (i == 0) {
                start = 1;
            } else {
                start = 0;
            }
            int limit = Math.min(9, rem);
            for (int d = start; d <= limit; d++) {
                if (rem - d <= 9 * (n - i - 1)) {
                    min.append(d);
                    rem -= d;
                    break;
                }
            }
        }
        rem = s;
        for (int i = 0; i < n; i++) {
            int d = Math.min(9, rem);
            max.append(d);
            rem -= d;
        }
        System.out.println(min + " " + max);
    }
}
