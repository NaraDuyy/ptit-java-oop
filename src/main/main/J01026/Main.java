package J01026;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            long r = (long) Math.sqrt((double) n);
            while (r * r > n) {
                r--;
            }
            while ((r + 1) * (r + 1) <= n) {
                r++;
            }
            if (r * r == n) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
