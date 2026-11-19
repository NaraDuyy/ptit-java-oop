package J020356;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = sc.nextInt();
        if (s > 9 * n || (s == 0 && n > 1)) {
            System.out.println("-1 -1");
            return;
        }
        if (s == 0) {
            System.out.println("0 0");
            return;
        }
        int[] mn = new int[n];
        int first = Math.max(1, s - 9 * (n - 1));
        mn[0] = first;
        int rem = s - first;
        for (int i = n - 1; i >= 1; i--) {
            mn[i] = Math.min(9, rem);
            rem -= mn[i];
        }
        int[] mx = new int[n];
        rem = s;
        for (int i = 0; i < n; i++) {
            mx[i] = Math.min(9, rem);
            rem -= mx[i];
        }
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < n; i++) {
            a.append(mn[i]);
            b.append(mx[i]);
        }
        System.out.println(a + " " + b);
    }
}
