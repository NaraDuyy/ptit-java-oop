package J01023;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < t; i++) {
            String line = sc.nextLine().replaceAll("\\s+", "");
            System.out.println(solve(line));
        }
    }

    static String solve(String line) {
        int eq = line.indexOf('=');
        String left = line.substring(0, eq);
        String right = line.substring(eq + 1);
        String patA = left.substring(0, 2);
        char patOp = left.charAt(2);
        String patB = left.substring(3);
        String patC = right;
        String ops = "+-*/";
        for (int a = 10; a <= 99; a++) {
            if (!fits(patA, a)) {
                continue;
            }
            for (int b = 10; b <= 99; b++) {
                if (!fits(patB, b)) {
                    continue;
                }
                for (int o = 0; o < ops.length(); o++) {
                    char op = ops.charAt(o);
                    if (patOp != '?' && patOp != op) {
                        continue;
                    }
                    if (op == '/' && a % b != 0) {
                        continue;
                    }
                    int r = apply(a, op, b);
                    if (r >= 10 && r <= 99 && fits(patC, r)) {
                        return String.format("%d %c %d = %d", a, op, b, r);
                    }
                }
            }
        }
        return "WRONG PROBLEM!";
    }

    static int apply(int a, char op, int b) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            default:
                return a / b;
        }
    }

    static boolean fits(String pattern, int value) {
        String v = String.valueOf(value);
        if (v.length() != pattern.length()) {
            return false;
        }
        for (int i = 0; i < v.length(); i++) {
            char p = pattern.charAt(i);
            if (p != '?' && p != v.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
