package JKT013;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            List<String> list = new ArrayList<>();
            for (int len = n; len >= 1; len--) {
                for (int mask = (1 << len) - 1; mask >= 0; mask--) {
                    StringBuilder sb = new StringBuilder();
                    for (int b = len - 1; b >= 0; b--) {
                        if (((mask >> b) & 1) == 1) {
                            sb.append('8');
                        } else {
                            sb.append('6');
                        }
                    }
                    list.add(sb.toString());
                }
            }
            out.append(list.size()).append("\n");
            out.append(String.join(" ", list)).append("\n");
        }
        System.out.print(out);
    }
}
