package J03021;

import java.util.Scanner;

public class Main {
    static int keyOf(char c) {
        char u = Character.toUpperCase(c);
        if ("ABC".indexOf(u) >= 0) return 2;
        if ("DEF".indexOf(u) >= 0) return 3;
        if ("GHI".indexOf(u) >= 0) return 4;
        if ("JKL".indexOf(u) >= 0) return 5;
        if ("MNO".indexOf(u) >= 0) return 6;
        if ("PQRS".indexOf(u) >= 0) return 7;
        if ("TUV".indexOf(u) >= 0) return 8;
        if ("WXYZ".indexOf(u) >= 0) return 9;
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            String line = sc.nextLine();
            StringBuilder digits = new StringBuilder();
            for (char c : line.toCharArray()) {
                int k = keyOf(c);
                if (k != -1) {
                    digits.append(k);
                }
            }
            String d = digits.toString();
            boolean ok = true;
            int i = 0;
            int j = d.length() - 1;
            while (i < j) {
                if (d.charAt(i) != d.charAt(j)) {
                    ok = false;
                    break;
                }
                i++;
                j--;
            }
            if (ok) {
                out.append("YES").append("\n");
            } else {
                out.append("NO").append("\n");
            }
        }
        System.out.print(out);
    }
}
