package J03013;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    private static BigInteger parse(String s) {
        if (s.isEmpty()) {
            return BigInteger.ZERO;
        }
        return new BigInteger(s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            String x = sc.nextLine().trim();
            String y = sc.nextLine().trim();
            sb.append(parse(x).subtract(parse(y)).abs()).append("\n");
        }
        System.out.print(sb);
    }
}
