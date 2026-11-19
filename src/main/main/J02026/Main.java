package J02026;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static void generate(int[] a, int k, int start, int[] cur, int depth, StringBuilder sb) {
        if (depth == k) {
            for (int i = 0; i < k; i++) {
                if (i > 0) {
                    sb.append(' ');
                }
                sb.append(cur[i]);
            }
            sb.append('\n');
            return;
        }
        for (int i = start; i <= a.length - (k - depth); i++) {
            cur[depth] = a[i];
            generate(a, k, i + 1, cur, depth + 1, sb);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a);
            generate(a, k, 0, new int[k], 0, sb);
        }
        System.out.print(sb);
    }
}
