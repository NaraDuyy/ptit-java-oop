package J02008;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BigInteger[] lcm = new BigInteger[101];
        lcm[0] = BigInteger.ONE;
        for (int i = 1; i <= 100; i++) {
            BigInteger bi = BigInteger.valueOf(i);
            lcm[i] = lcm[i - 1].multiply(bi).divide(lcm[i - 1].gcd(bi));
        }
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            sb.append(lcm[n]).append("\n");
        }
        System.out.print(sb);
    }
}
