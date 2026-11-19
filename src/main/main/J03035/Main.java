package J03035;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            String a = sc.next();
            String b = sc.next();
            long eq = 1;
            long gt = 0;
            for (int i = 0; i < a.length(); i++) {
                int bd = b.charAt(i) - '0';
                List<Integer> options = new ArrayList<>();
                if (a.charAt(i) == '?') {
                    for (int d = 0; d <= 9; d++) {
                        options.add(d);
                    }
                } else {
                    options.add(a.charAt(i) - '0');
                }
                long ngt = gt * options.size();
                long neq = 0;
                for (int d : options) {
                    if (d > bd) {
                        ngt += eq;
                    } else if (d == bd) {
                        neq += eq;
                    }
                }
                eq = neq;
                gt = ngt;
            }
            out.append(gt).append('\n');
        }
        System.out.print(out);
    }
}
