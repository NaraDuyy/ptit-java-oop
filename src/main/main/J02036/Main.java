package J02036;
import java.util.Scanner;

public class Main {
    static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            long[] b = new long[n + 1];
            b[0] = a[0];
            b[n] = a[n - 1];
            for (int i = 1; i < n; i++) {
                b[i] = a[i - 1] / gcd(a[i - 1], a[i]) * a[i];
            }
            for (int i = 0; i <= n; i++) {
                sb.append(b[i]);
                sb.append(i < n ? " " : "\n");
            }
        }
        System.out.print(sb);
    }
}
