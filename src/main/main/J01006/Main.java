package J01006;

import java.util.Scanner;

public class Main {
    static long fibonacci(int n) {
        if (n <= 2) {
            return 1;
        }
        long a = 1;
        long b = 1;
        for (int i = 3; i <= n; i++) {
            long c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            System.out.println(fibonacci(n));
        }
    }
}
