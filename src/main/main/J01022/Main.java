package J01022;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long[] len = new long[93];
        len[1] = 1;
        len[2] = 1;
        for (int i = 3; i < len.length; i++) {
            len[i] = len[i - 1] + len[i - 2];
        }
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            System.out.println(charAt(n, k, len));
        }
    }

    static char charAt(int n, long k, long[] len) {
        while (n > 2) {
            if (k <= len[n - 2]) {
                n -= 2;
            } else {
                k -= len[n - 2];
                n -= 1;
            }
        }
        if (n == 1) {
            return '0';
        }
        return '1';
    }
}
