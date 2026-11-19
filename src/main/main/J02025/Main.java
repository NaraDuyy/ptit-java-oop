package J02025;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    static boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int d = 2; d * d <= x; d++) {
            if (x % d == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a);
            List<int[]> subsets = new ArrayList<>();
            for (int mask = 1; mask < (1 << n); mask++) {
                int sum = 0;
                int[] s = new int[Integer.bitCount(mask)];
                int idx = 0;
                for (int i = n - 1; i >= 0; i--) {
                    if (((mask >> i) & 1) == 1) {
                        s[idx++] = a[i];
                        sum += a[i];
                    }
                }
                if (isPrime(sum)) {
                    subsets.add(s);
                }
            }
            subsets.sort((x, y) -> {
                int len = Math.min(x.length, y.length);
                for (int i = 0; i < len; i++) {
                    if (x[i] != y[i]) {
                        return Integer.compare(x[i], y[i]);
                    }
                }
                return Integer.compare(x.length, y.length);
            });
            for (int[] s : subsets) {
                for (int i = 0; i < s.length; i++) {
                    if (i > 0) {
                        sb.append(' ');
                    }
                    sb.append(s[i]);
                }
                sb.append('\n');
            }
        }
        System.out.print(sb);
    }
}
