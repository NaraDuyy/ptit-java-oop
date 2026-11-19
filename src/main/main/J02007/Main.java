package J02007;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int tc = 1; tc <= t; tc++) {
            int n = sc.nextInt();
            Map<Integer, Integer> cnt = new LinkedHashMap<>();
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                cnt.merge(x, 1, Integer::sum);
            }
            System.out.println("Test " + tc + ":");
            for (Map.Entry<Integer, Integer> e : cnt.entrySet()) {
                System.out.printf("%d xuat hien %d lan%n", e.getKey(), e.getValue());
            }
        }
    }
}
