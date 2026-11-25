package J01004;

import java.util.Scanner;

public class Main {
    static boolean laSoNguyenTo(long n) {
        if (n < 2) {
            return false;
        }
        for (long i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            long n = sc.nextLong();
            if (laSoNguyenTo(n)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
