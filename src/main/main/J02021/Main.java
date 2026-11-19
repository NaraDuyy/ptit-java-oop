package J02021;

import java.util.Scanner;

public class Main {
    static int n;
    static int k;
    static int count;
    static int[] cur;
    static StringBuilder sb = new StringBuilder();

    static void gen(int pos, int start) {
        if (pos == k) {
            if (count > 0) {
                sb.append(' ');
            }
            for (int i = 0; i < k; i++) {
                sb.append(cur[i]);
            }
            count++;
            return;
        }
        for (int v = start; v <= n; v++) {
            cur[pos] = v;
            gen(pos + 1, v + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        cur = new int[k];
        gen(0, 1);
        System.out.println(sb);
        System.out.println("Tong cong co " + count + " to hop");
    }
}
