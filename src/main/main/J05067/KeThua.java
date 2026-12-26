package J05067;

import java.util.ArrayList;
import java.util.Scanner;

// Lop cha: phan chung cua moi don hang
abstract class DonHang {
    protected String ma;
    protected long soLuong;

    public DonHang(String ma, long soLuong) {
        this.ma = ma;
        this.soLuong = soLuong;
    }

    // Moi lop con tu viet 2 phuong thuc nay
    public abstract long getDonGia();

    // Thue tinh theo phan nghin: 3% = 30, 3.5% = 35, 2% = 20 (de khong phai dung so thuc)
    public abstract long getPhanNghinThue();

    public String getHang() {
        String h = ma.substring(ma.length() - 2);
        if (h.equals("BP")) return "British Petro";
        if (h.equals("ES")) return "Esso";
        if (h.equals("SH")) return "Shell";
        if (h.equals("CA")) return "Castrol";
        if (h.equals("MO")) return "Mobil";
        return "Trong Nuoc";
    }

    public long getThue() {
        if (ma.endsWith("TN")) return 0;
        return getDonGia() * soLuong * getPhanNghinThue() / 1000;
    }

    public long getThanhTien() {
        return getDonGia() * soLuong + getThue();
    }

    @Override
    public String toString() {
        return ma + " " + getHang() + " " + getDonGia() + " " + getThue() + " " + getThanhTien();
    }
}

class Xang extends DonHang {
    public Xang(String ma, long soLuong) {
        super(ma, soLuong);
    }

    @Override
    public long getDonGia() {
        return 128000;
    }

    @Override
    public long getPhanNghinThue() {
        return 30;
    }
}

class Dau extends DonHang {
    public Dau(String ma, long soLuong) {
        super(ma, soLuong);
    }

    @Override
    public long getDonGia() {
        return 11200;
    }

    @Override
    public long getPhanNghinThue() {
        return 35;
    }
}

class Nhot extends DonHang {
    public Nhot(String ma, long soLuong) {
        super(ma, soLuong);
    }

    @Override
    public long getDonGia() {
        return 9700;
    }

    @Override
    public long getPhanNghinThue() {
        return 20;
    }
}

public class KeThua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<DonHang> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.next();
            long soLuong = sc.nextLong();

            if (ma.startsWith("X")) ds.add(new Xang(ma, soLuong));
            else if (ma.startsWith("D")) ds.add(new Dau(ma, soLuong));
            else ds.add(new Nhot(ma, soLuong));
        }
        for (DonHang dh : ds) System.out.println(dh);
    }
}
