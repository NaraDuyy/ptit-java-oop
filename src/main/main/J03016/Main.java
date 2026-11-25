package J03016;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        BigInteger eleven = BigInteger.valueOf(11);
        while (t-- > 0) {
            BigInteger n = new BigInteger(sc.next());
            if (n.mod(eleven).signum() == 0) {
                sb.append(1).append("\n");
            } else {
                sb.append(0).append("\n");
            }
        }
        System.out.print(sb);
    }
}
