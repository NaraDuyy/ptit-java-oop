package J02027;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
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
            long count = 0;
            int lo = 0;
            for (int j = 0; j < n; j++) {
                while (a[j] - a[lo] >= k) {
                    lo++;
                }
                count += j - lo;
            }
            sb.append(count).append('\n');
        }
        System.out.print(sb);
    }
}
