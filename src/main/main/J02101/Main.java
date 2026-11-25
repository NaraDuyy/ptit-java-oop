package J02101;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            int n = sc.nextInt();
            int[][] a = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = sc.nextInt();
                }
            }
            boolean first = true;
            for (int i = 0; i < n; i++) {
                for (int k = 0; k < n; k++) {
                    int j;
                    if (i % 2 == 0) {
                        j = k;
                    } else {
                        j = n - 1 - k;
                    }
                    if (!first) {
                        sb.append(' ');
                    }
                    sb.append(a[i][j]);
                    first = false;
                }
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
