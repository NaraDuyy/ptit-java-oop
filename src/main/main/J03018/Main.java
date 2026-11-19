package J03018;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            String n = sc.next();
            int len = n.length();
            int r = Integer.parseInt(n.substring(Math.max(0, len - 2))) % 4;
            long sum = 1;
            for (int base = 2; base <= 4; base++) {
                long p = 1;
                for (int i = 0; i < r; i++) {
                    p = p * base % 5;
                }
                sum += p;
            }
            out.append(sum % 5).append("\n");
        }
        System.out.print(out);
    }
}
