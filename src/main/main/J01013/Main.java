package J01013;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int maxV = 2000000;
        int[] spf = new int[maxV + 1];
        for (int i = 2; i <= maxV; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= maxV; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            while (x > 1) {
                int p = spf[x];
                total += p;
                x /= p;
            }
        }
        System.out.println(total);
    }
}
