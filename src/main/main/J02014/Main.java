package J02014;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            long total = 0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
                total += a[i];
            }
            long left = 0;
            int ans = -1;
            for (int i = 0; i < n; i++) {
                long right = total - left - a[i];
                if (left == right) {
                    ans = i + 1;
                    break;
                }
                left += a[i];
            }
            sb.append(ans).append("\n");
        }
        System.out.print(sb);
    }
}
