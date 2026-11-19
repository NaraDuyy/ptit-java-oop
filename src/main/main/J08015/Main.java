package J08015;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            Map<Long, Long> dem = new HashMap<>();
            for (int i = 0; i < n; i++) {
                long a = sc.nextLong();
                dem.merge(a, 1L, Long::sum);
            }
            long ketQua = 0;
            for (Map.Entry<Long, Long> e : dem.entrySet()) {
                long v = e.getKey();
                long c = e.getValue();
                long bu = k - v;
                if (bu == v) {
                    ketQua += c * (c - 1) / 2;
                } else if (v < bu && dem.containsKey(bu)) {
                    ketQua += c * dem.get(bu);
                }
            }
            sb.append(ketQua).append('\n');
        }
        System.out.print(sb);
    }
}
