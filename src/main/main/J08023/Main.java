package J08023;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] h = new long[n + 1];
            for (int i = 0; i < n; i++) {
                h[i] = sc.nextLong();
            }
            h[n] = 0;
            Stack<Integer> stack = new Stack<>();
            long best = 0;
            for (int i = 0; i <= n; i++) {
                while (!stack.isEmpty() && h[stack.peek()] >= h[i]) {
                    long height = h[stack.pop()];
                    int left = 0;
                    if (!stack.isEmpty()) {
                        left = stack.peek() + 1;
                    }
                    long width = i - left;
                    best = Math.max(best, height * width);
                }
                stack.push(i);
            }
            sb.append(best).append("\n");
        }
        System.out.print(sb);
    }
}
