package J02022;

import java.util.Scanner;

public class Main {
    static int n;
    static boolean[] used;
    static int[] perm;
    static StringBuilder sb;

    static void gen(int pos) {
        if (pos == n) {
            for (int i = 0; i < n; i++) {
                sb.append(perm[i]);
            }
            sb.append('\n');
            return;
        }
        for (int d = 1; d <= n; d++) {
            if (used[d]) {
                continue;
            }
            if (pos > 0 && Math.abs(perm[pos - 1] - d) == 1) {
                continue;
            }
            used[d] = true;
            perm[pos] = d;
            gen(pos + 1);
            used[d] = false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            n = sc.nextInt();
            used = new boolean[n + 1];
            perm = new int[n];
            sb = new StringBuilder();
            gen(0);
            out.append(sb).append('\n');
        }
        System.out.print(out);
    }
}
