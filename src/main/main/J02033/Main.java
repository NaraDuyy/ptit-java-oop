package J02033;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        Arrays.sort(a);
        for (int i = 0; i < n && k > 0 && a[i] < 0; i++) {
            a[i] = -a[i];
            k--;
        }
        long sum = 0;
        long minAbs = Long.MAX_VALUE;
        for (long x : a) {
            sum += x;
            minAbs = Math.min(minAbs, Math.abs(x));
        }
        if (k % 2 == 1) {
            sum -= 2 * minAbs;
        }
        System.out.println(sum);
    }
}
