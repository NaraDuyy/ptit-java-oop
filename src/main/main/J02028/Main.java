package J02028;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            boolean found = false;
            long sum = 0;
            int l = 0;
            for (int r = 0; r < n; r++) {
                sum += a[r];
                while (l <= r && sum > k) {
                    sum -= a[l];
                    l++;
                }
                if (l <= r && sum == k) {
                    found = true;
                    break;
                }
            }
            if (found) {
                sb.append("YES");
            } else {
                sb.append("NO");
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
