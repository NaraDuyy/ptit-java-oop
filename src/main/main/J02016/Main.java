package J02016;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] sq = new long[n];
            for (int i = 0; i < n; i++) {
                long x = sc.nextLong();
                sq[i] = x * x;
            }
            Arrays.sort(sq);
            boolean found = false;
            for (int k = n - 1; k >= 2 && !found; k--) {
                int i = 0;
                int j = k - 1;
                while (i < j) {
                    long s = sq[i] + sq[j];
                    if (s == sq[k]) {
                        found = true;
                        break;
                    }
                    if (s < sq[k]) {
                        i++;
                    } else {
                        j--;
                    }
                }
            }
            if (found) {
                sb.append("YES");
            } else {
                sb.append("NO");
            }
            sb.append("\n");
        }
        System.out.print(sb);
    }
}
