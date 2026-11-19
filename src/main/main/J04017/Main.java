package J04017;

import java.util.Scanner;

public class Main {
    static class Matrix {
        private int n;
        private int m;
        private int[][] a;

        public Matrix(int n, int m) {
            this.n = n;
            this.m = m;
            this.a = new int[n][m];
        }

        public void nextMatrix(Scanner sc) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    a[i][j] = sc.nextInt();
                }
            }
        }

        public Matrix trans() {
            Matrix result = new Matrix(m, n);
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    result.a[j][i] = a[i][j];
                }
            }
            return result;
        }

        public Matrix mul(Matrix other) {
            Matrix result = new Matrix(n, other.m);
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < other.m; j++) {
                    for (int k = 0; k < m; k++) {
                        result.a[i][j] += a[i][k] * other.a[k][j];
                    }
                }
            }
            return result;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    sb.append(a[i][j]);
                    if (j < m - 1) {
                        sb.append(" ");
                    }
                }
                if (i < n - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt(), m = sc.nextInt();
            Matrix a = new Matrix(n, m);
            a.nextMatrix(sc);
            Matrix b = a.trans();
            System.out.println(a.mul(b));
        }
    }
}
