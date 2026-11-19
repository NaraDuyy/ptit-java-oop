package J02102;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] vals = new int[n * n];
        for (int i = 0; i < n * n; i++) {
            vals[i] = sc.nextInt();
        }
        Arrays.sort(vals);
        int[][] res = new int[n][n];
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = n - 1;
        int idx = 0;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) {
                res[top][j] = vals[idx++];
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                res[i][right] = vals[idx++];
            }
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    res[bottom][j] = vals[idx++];
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    res[i][left] = vals[idx++];
                }
                left++;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j > 0) {
                    sb.append(' ');
                }
                sb.append(res[i][j]);
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
