package J02009;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] kh = new int[n][2];
        for (int i = 0; i < n; i++) {
            kh[i][0] = sc.nextInt();
            kh[i][1] = sc.nextInt();
        }
        Arrays.sort(kh, Comparator.comparingInt(a -> a[0]));
        long end = 0;
        for (int[] k : kh) {
            end = Math.max(end, k[0]) + k[1];
        }
        System.out.println(end);
    }
}
