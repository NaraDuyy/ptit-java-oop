package J08022;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            long[] r = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
                r[i] = -1;
            }
            Stack<Integer> stack = new Stack<>();
            for (int i = 0; i < n; i++) {
                while (!stack.isEmpty() && a[stack.peek()] < a[i]) {
                    r[stack.pop()] = a[i];
                }
                stack.push(i);
            }
            for (int i = 0; i < n; i++) {
                sb.append(r[i]);
                if (i + 1 < n) {
                    sb.append(" ");
                } else {
                    sb.append("\n");
                }
            }
        }
        System.out.print(sb);
    }
}
