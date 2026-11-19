package J01020;
import java.util.Scanner;

public class Main {
    private static final int FULL = 1023;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            long n = sc.nextLong();
            System.out.println(solve(n));
        }
    }

    static String solve(long n) {
        if (n == 0) {
            return "Impossible";
        }
        int mask = 0;
        long value = 0;
        while (mask != FULL) {
            value += n;
            mask |= digitMask(value);
        }
        return String.valueOf(value);
    }

    static int digitMask(long value) {
        int mask = 0;
        while (value > 0) {
            mask |= 1 << (value % 10);
            value /= 10;
        }
        return mask;
    }
}
