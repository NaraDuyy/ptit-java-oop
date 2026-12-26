import java.util.Scanner;

class Pair {
    private int first, second;

    public Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }

    private static boolean laNguyenTo(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public boolean isPrime() {
        return laNguyenTo(first) && laNguyenTo(second);
    }

    public int getChenhLech() {
        return Math.abs(second - first);
    }

    @Override
    public String toString() {
        return "(" + first + "," + second + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int dem = 0;
            Pair dau = null;      // cap co p nho nhat
            Pair ganNhat = null;  // cap co chenh lech nho nhat
            for (int p = 2; p <= n - p; p++) {
                Pair x = new Pair(p, n - p);
                if (x.isPrime()) {
                    dem++;
                    if (dau == null) dau = x;
                    if (ganNhat == null || x.getChenhLech() < ganNhat.getChenhLech()) ganNhat = x;
                }
            }
            if (dem == 0) System.out.println(-1);
            else System.out.println(dem + " " + dau + " " + ganNhat);
        }
    }
}
