package J08021;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            String s = sc.next();
            Stack<Integer> stack = new Stack<>();
            stack.push(-1);
            int best = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '(') {
                    stack.push(i);
                } else {
                    stack.pop();
                    if (stack.isEmpty()) {
                        stack.push(i);
                    } else {
                        best = Math.max(best, i - stack.peek());
                    }
                }
            }
            sb.append(best).append("\n");
        }
        System.out.print(sb);
    }
}
