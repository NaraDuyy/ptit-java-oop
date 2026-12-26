import java.util.*;

public class Main {
    static long[] f = new long[100]; // f[i] = do dai cua X[i]

    static int tim(int n, long k) {
        if (n == 1) return 0;
        if (n == 2) return 1;
        if (k <= f[n - 2]) return tim(n - 2, k); // nam o nua dau
        return tim(n - 1, k - f[n - 2]);         // nam o nua sau
    }

    public static void main(String[] args) {
        f[1] = 1;
        f[2] = 1;
        for (int i = 3; i <= 92; i++) f[i] = f[i - 2] + f[i - 1];
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) System.out.println(tim(sc.nextInt(), sc.nextLong()));
    }
}
