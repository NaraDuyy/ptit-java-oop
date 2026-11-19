package J02103;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int tc = 1; tc <= t; tc++) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            long[][] a = new long[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    a[i][j] = sc.nextLong();
                }
            }
            sb.append("Test ").append(tc).append(":\n");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    long sum = 0;
                    for (int k = 0; k < m; k++) {
                        sum += a[i][k] * a[j][k];
                    }
                    if (j > 0) {
                        sb.append(' ');
                    }
                    sb.append(sum);
                }
                sb.append('\n');
            }
        }
        System.out.print(sb);
    }
}
