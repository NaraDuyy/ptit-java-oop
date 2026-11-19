package J02106;
import java.util.Scanner;

class HangNhiPhan02106 {
    private int[] gia;

    public HangNhiPhan02106(int a, int b, int c) {
        this.gia = new int[]{a, b, c};
    }

    public boolean motNhieuHonKhong() {
        int mot = 0;
        for (int x : gia) {
            mot += x;
        }
        return mot > gia.length - mot;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int dem = 0;
        for (int i = 0; i < n; i++) {
            HangNhiPhan02106 h = new HangNhiPhan02106(sc.nextInt(), sc.nextInt(), sc.nextInt());
            if (h.motNhieuHonKhong()) {
                dem++;
            }
        }
        System.out.println(dem);
    }
}
