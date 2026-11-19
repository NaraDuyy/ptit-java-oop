package J03017;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            String s = sc.nextLine().trim();
            char[] st = new char[s.length()];
            int top = 0;
            int count = 0;
            for (char c : s.toCharArray()) {
                st[top++] = c;
                if (top >= 3 && st[top - 3] == '1' && st[top - 2] == '0' && st[top - 1] == '0') {
                    top -= 3;
                    count++;
                }
            }
            out.append(count * 3).append("\n");
        }
        System.out.print(out);
    }
}
