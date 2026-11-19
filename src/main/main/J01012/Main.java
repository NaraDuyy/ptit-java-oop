package J01012;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            long n = sc.nextLong();
            int count = 0;
            for (long d = 1; d * d <= n; d++) {
                if (n % d == 0) {
                    long e = n / d;
                    if (d % 2 == 0) {
                        count++;
                    }
                    if (e != d && e % 2 == 0) {
                        count++;
                    }
                }
            }
            System.out.println(count);
        }
    }
}
