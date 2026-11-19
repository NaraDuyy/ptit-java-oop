package J02105;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class MaTranKe02105 {
    private int n;
    private int[][] a;

    public MaTranKe02105(int n) {
        this.n = n;
        this.a = new int[n][n];
    }

    public void nhap(Scanner sc) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }
    }

    public String danhSachKe(int i) {
        List<Integer> ds = new ArrayList<>();
        for (int j = 0; j < n; j++) {
            if (a[i][j] != 0) {
                ds.add(j + 1);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < ds.size(); k++) {
            if (k > 0) {
                sb.append(' ');
            }
            sb.append(ds.get(k));
        }
        return sb.toString();
    }

    public int getN() {
        return n;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        MaTranKe02105 g = new MaTranKe02105(n);
        g.nhap(sc);
        for (int i = 0; i < n; i++) {
            System.out.println(String.format("List(%d) = %s", i + 1, g.danhSachKe(i)));
        }
    }
}
