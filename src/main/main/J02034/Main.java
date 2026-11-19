package J02034;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean[] present = new boolean[201];
        int max = 0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            present[x] = true;
            max = Math.max(max, x);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= max; i++) {
            if (!present[i]) {
                sb.append(i).append("\n");
            }
        }
        if (sb.length() == 0) {
            sb.append("Excellent!\n");
        }
        System.out.print(sb);
    }
}
