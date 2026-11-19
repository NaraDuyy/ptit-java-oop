package J05017;

import java.util.ArrayList;
import java.util.Scanner;

class HoaDon05017 {
    private String ma;
    private String ten;
    private long tongTien;

    public HoaDon05017(String ma, String ten, int chiSoCu, int chiSoMoi) {
        this.ma = ma;
        this.ten = ten;
        long tieuThu = chiSoMoi - chiSoCu;
        long tienNuoc = Math.min(tieuThu, 50) * 100
                + Math.max(0, Math.min(tieuThu, 100) - 50) * 150
                + Math.max(0, tieuThu - 100) * 200;
        long phuPhi;
        if (tieuThu <= 50) {
            phuPhi = 2;
        } else if (tieuThu <= 100) {
            phuPhi = 3;
        } else {
            phuPhi = 5;
        }
        this.tongTien = (tienNuoc * (100 + phuPhi) + 50) / 100;
    }

    public long getTongTien() {
        return tongTien;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d", ma, ten, tongTien);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<HoaDon05017> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            int chiSoCu = Integer.parseInt(sc.nextLine().trim());
            int chiSoMoi = Integer.parseInt(sc.nextLine().trim());
            ds.add(new HoaDon05017(String.format("KH%02d", i), ten, chiSoCu, chiSoMoi));
        }
        ds.sort((a, b) -> Long.compare(b.getTongTien(), a.getTongTien()));
        for (HoaDon05017 hd : ds) {
            System.out.println(hd);
        }
    }
}
