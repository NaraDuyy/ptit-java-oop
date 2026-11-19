package J08026;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int s = sc.nextInt();
            int d = sc.nextInt();
            out.append(bfs(s, d, 20000)).append("\n");
        }
        System.out.print(out);
    }

    static int bfs(int s, int target, int limit) {
        if (s == target) {
            return 0;
        }
        int[] dist = new int[limit + 1];
        Arrays.fill(dist, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        dist[s] = 0;
        q.add(s);
        while (!q.isEmpty()) {
            int u = q.poll();
            int[] next = {u - 1, u * 2};
            for (int v : next) {
                if (v < 0 || v > limit || dist[v] != -1) {
                    continue;
                }
                dist[v] = dist[u] + 1;
                if (v == target) {
                    return dist[v];
                }
                q.add(v);
            }
        }
        return -1;
    }
}
