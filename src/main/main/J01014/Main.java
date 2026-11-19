package J01014;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            long n = sc.nextLong();
            long largest = 1;
            for (long p = 2; p * p <= n; p++) {
                while (n % p == 0) {
                    n /= p;
                    largest = p;
                }
            }
            if (n > 1) {
                largest = n;
            }
            System.out.println(largest);
        }
    }
}
