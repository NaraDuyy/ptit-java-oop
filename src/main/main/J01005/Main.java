package J01005;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int test = 0; test < t; test++) {
            int n = sc.nextInt();
            double h = sc.nextDouble();
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i < n; i++) {
                double d = h * Math.sqrt((double) i / n);
                if (i > 1) {
                    sb.append(" ");
                }
                sb.append(String.format(Locale.US, "%.6f", d));
            }
            System.out.println(sb);
        }
    }
}
