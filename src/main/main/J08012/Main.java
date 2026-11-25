package J08012;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] bac = new int[n + 1];
        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            bac[u]++;
            bac[v]++;
        }
        boolean laHinhSao = false;
        for (int i = 1; i <= n; i++) {
            if (bac[i] == n - 1) {
                laHinhSao = true;
                break;
            }
        }
        if (laHinhSao) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
