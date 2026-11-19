package J01008;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 1; i <= t; i++) {
            long n = sc.nextLong();
            StringBuilder sb = new StringBuilder(String.format("Test %d:", i));
            for (long p = 2; p * p <= n; p++) {
                int k = 0;
                while (n % p == 0) {
                    n /= p;
                    k++;
                }
                if (k > 0) {
                    sb.append(String.format(" %d(%d)", p, k));
                }
            }
            if (n > 1) {
                sb.append(String.format(" %d(1)", n));
            }
            System.out.println(sb);
        }
    }
}
