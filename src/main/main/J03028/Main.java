package J03028;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            String s = sc.next();
            int half = s.length() / 2;
            String left = s.substring(0, half);
            String right = s.substring(half);
            char[] a = rotate(left, valueSum(left));
            char[] b = rotate(right, valueSum(right));
            char[] r = new char[half];
            for (int i = 0; i < half; i++) {
                r[i] = (char) ('A' + (a[i] - 'A' + b[i] - 'A') % 26);
            }
            out.append(r).append('\n');
        }
        System.out.print(out);
    }

    static int valueSum(String s) {
        int sum = 0;
        for (char c : s.toCharArray()) {
            sum += c - 'A';
        }
        return sum % 26;
    }

    static char[] rotate(String s, int shift) {
        char[] res = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            res[i] = (char) ('A' + (s.charAt(i) - 'A' + shift) % 26);
        }
        return res;
    }
}
