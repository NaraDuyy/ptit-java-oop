package J02017;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] stack = new int[n];
        int top = 0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (top > 0 && (stack[top - 1] + x) % 2 == 0) {
                top--;
            } else {
                stack[top++] = x;
            }
        }
        System.out.println(top);
    }
}
