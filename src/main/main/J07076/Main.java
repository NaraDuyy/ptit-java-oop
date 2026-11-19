package J07076;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MATRIX.in"));
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int i = sc.nextInt();
            MaTran a = new MaTran(n, m);
            a.nhap(sc);
            a.sapXepCot(i - 1);
            sb.append(a);
        }
        sc.close();
        System.out.print(sb);
    }
}

class MaTran {
    private final int n;
    private final int m;
    private final int[][] a;

    public MaTran(int n, int m) {
        this.n = n;
        this.m = m;
        this.a = new int[n][m];
    }

    public void nhap(Scanner sc) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }
    }

    public void sapXepCot(int c) {
        int[] cot = new int[n];
        for (int r = 0; r < n; r++) {
            cot[r] = a[r][c];
        }
        java.util.Arrays.sort(cot);
        for (int r = 0; r < n; r++) {
            a[r][c] = cot[r];
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (j > 0) {
                    sb.append(' ');
                }
                sb.append(a[i][j]);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
