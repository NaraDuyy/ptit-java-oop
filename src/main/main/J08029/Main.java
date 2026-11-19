package J08029;

import java.util.*;

public class Main {
    static final int[] DX = {1, 2, 2, 1, -1, -2, -2, -1};
    static final int[] DY = {2, 1, -1, -2, -2, -1, 1, 2};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            String from = sc.next();
            String to = sc.next();
            out.append(knight(from, to)).append("\n");
        }
        System.out.print(out);
    }

    static int knight(String from, String to) {
        int sx = from.charAt(0) - 'a';
        int sy = from.charAt(1) - '1';
        int tx = to.charAt(0) - 'a';
        int ty = to.charAt(1) - '1';
        int[][] dist = new int[8][8];
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }
        ArrayDeque<int[]> q = new ArrayDeque<>();
        dist[sx][sy] = 0;
        q.add(new int[]{sx, sy});
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            if (cur[0] == tx && cur[1] == ty) {
                return dist[tx][ty];
            }
            for (int k = 0; k < 8; k++) {
                int nx = cur[0] + DX[k];
                int ny = cur[1] + DY[k];
                if (nx < 0 || nx >= 8 || ny < 0 || ny >= 8 || dist[nx][ny] != -1) {
                    continue;
                }
                dist[nx][ny] = dist[cur[0]][cur[1]] + 1;
                q.add(new int[]{nx, ny});
            }
        }
        return -1;
    }
}
