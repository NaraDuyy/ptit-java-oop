package J01007;

import java.util.Scanner;

public class Main {
    static boolean laSoFibonacci(long n) {
        long a = 0;
        long b = 1;
        while (a < n) {
            long c = a + b;
            a = b;
            b = c;
        }
        return a == n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            long n = sc.nextLong();
            System.out.println(laSoFibonacci(n) ? "YES" : "NO");
        }
    }
}
