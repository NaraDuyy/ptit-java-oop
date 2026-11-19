package J08025;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        int[][] squares = {{0, 1, 3, 4}, {1, 2, 4, 5}};
        while (t-- > 0) {
            String start = readState(sc);
            String target = readState(sc);
            sb.append(bfs(start, target, squares)).append("\n");
        }
        System.out.print(sb);
    }

    private static String readState(Scanner sc) {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            s.append(sc.next());
        }
        return s.toString();
    }

    private static int bfs(String start, String target, int[][] squares) {
        if (start.equals(target)) {
            return 0;
        }
        Map<String, Integer> dist = new HashMap<>();
        Deque<String> queue = new ArrayDeque<>();
        dist.put(start, 0);
        queue.add(start);
        while (!queue.isEmpty()) {
            String cur = queue.poll();
            int d = dist.get(cur);
            for (int[] sq : squares) {
                String next = rotate(cur, sq);
                if (!dist.containsKey(next)) {
                    if (next.equals(target)) {
                        return d + 1;
                    }
                    dist.put(next, d + 1);
                    queue.add(next);
                }
            }
        }
        return -1;
    }

    private static String rotate(String state, int[] sq) {
        char[] c = state.toCharArray();
        char tl = c[sq[0]];
        char tr = c[sq[1]];
        char bl = c[sq[2]];
        char br = c[sq[3]];
        c[sq[1]] = tl;
        c[sq[3]] = tr;
        c[sq[2]] = br;
        c[sq[0]] = bl;
        return new String(c);
    }
}
