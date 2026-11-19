package J08024;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] parent = new int[n];
            int[] digit = new int[n];
            boolean[] visited = new boolean[n];
            int[] queue = new int[n];
            int head = 0;
            int tail = 0;
            int start = 9 % n;
            visited[start] = true;
            parent[start] = -1;
            digit[start] = 9;
            queue[tail++] = start;
            while (head < tail && !visited[0]) {
                int cur = queue[head++];
                int[] digits = {0, 9};
                for (int d : digits) {
                    int next = (cur * 10 + d) % n;
                    if (!visited[next]) {
                        visited[next] = true;
                        parent[next] = cur;
                        digit[next] = d;
                        queue[tail++] = next;
                    }
                }
            }
            StringBuilder number = new StringBuilder();
            int node = 0;
            while (node != -1) {
                number.append(digit[node]);
                node = parent[node];
            }
            sb.append(number.reverse()).append("\n");
        }
        System.out.print(sb);
    }
}
