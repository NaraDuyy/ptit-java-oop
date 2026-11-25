package JKT014;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int[] b = new int[n];
            Stack<Integer> st = new Stack<>();
            for (int i = 0; i < n; i++) {
                while (!st.isEmpty() && a[st.peek()] <= a[i]) {
                    st.pop();
                }
                if (st.isEmpty()) {
                    b[i] = i + 1;
                } else {
                    b[i] = i - st.peek();
                }
                st.push(i);
            }
            for (int i = 0; i < n; i++) {
                out.append(b[i]);
                if (i + 1 < n) {
                    out.append(" ");
                } else {
                    out.append("\n");
                }
            }
        }
        System.out.print(out);
    }
}
