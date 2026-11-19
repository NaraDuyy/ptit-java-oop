package J02019;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int[] sum = new int[b + 1];
        for (int i = 1; i <= b / 2; i++) {
            for (int j = 2 * i; j <= b; j += i) {
                sum[j] += i;
            }
        }
        int count = 0;
        for (int n = a; n <= b; n++) {
            if (sum[n] > n) {
                count++;
            }
        }
        System.out.println(count);
    }
}
