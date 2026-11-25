package J08028;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        long[] yellow = new long[n];
        long[] blue = new long[n];
        for (int i = 0; i < n; i++) {
            long a = sc.nextLong();
            yellow[i] = a;
            blue[i] = m - a;
        }
        System.out.println(Math.max(largestRectangle(yellow), largestRectangle(blue)));
    }

    static long largestRectangle(long[] h) {
        int n = h.length;
        int[] stack = new int[n + 1];
        int top = 0;
        long best = 0;
        for (int i = 0; i <= n; i++) {
            long cur;
            if (i == n) {
                cur = -1;
            } else {
                cur = h[i];
            }
            while (top > 0 && h[stack[top - 1]] >= cur) {
                long height = h[stack[--top]];
                int left;
                if (top == 0) {
                    left = -1;
                } else {
                    left = stack[top - 1];
                }
                long width = i - left - 1;
                best = Math.max(best, height * width);
            }
            stack[top++] = i;
        }
        return best;
    }
}
