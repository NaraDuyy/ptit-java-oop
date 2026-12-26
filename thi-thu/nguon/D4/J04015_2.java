import java.util.ArrayList;
import java.util.Scanner;

// Lop cha: phan chung cua moi giao vien
abstract class GiaoVien {
    protected String ma;
    protected String ten;
    protected long luong;

    public GiaoVien(String ma, String ten, long luong) {
        this.ma = ma;
        this.ten = ten;
        this.luong = luong;
    }

    // Moi lop con tu viet
    public abstract long getPhuCap();

    public int getBac() {
        return Integer.parseInt(ma.substring(2));
    }

    public long getThuNhap() {
        return luong * getBac() + getPhuCap();
    }

    public long getThue() {
        if (getThuNhap() <= 10000000) return 0;
        return (getThuNhap() - 10000000) * 10 / 100;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getBac() + " " + getPhuCap() + " " + getThuNhap() + " " + getThue() + " " + (getThuNhap() - getThue());
    }
}

class HieuTruong extends GiaoVien {
    public HieuTruong(String ma, String ten, long luong) {
        super(ma, ten, luong);
    }

    @Override
    public long getPhuCap() {
        return 2000000;
    }
}

class HieuPho extends GiaoVien {
    public HieuPho(String ma, String ten, long luong) {
        super(ma, ten, luong);
    }

    @Override
    public long getPhuCap() {
        return 900000;
    }
}

class GiaoVienThuong extends GiaoVien {
    public GiaoVienThuong(String ma, String ten, long luong) {
        super(ma, ten, luong);
    }

    @Override
    public long getPhuCap() {
        return 500000;
    }
}

// Thinh giang: ghi de ca thu nhap va thue
class ThinhGiang extends GiaoVien {
    public ThinhGiang(String ma, String ten, long luong) {
        super(ma, ten, luong);
    }

    @Override
    public long getPhuCap() {
        return 0;
    }

    @Override
    public long getThuNhap() {
        return luong * getBac() * 80 / 100;
    }

    @Override
    public long getThue() {
        return getThuNhap() * 10 / 100;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<GiaoVien> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long luong = Long.parseLong(sc.nextLine().trim());

            if (ma.startsWith("HT")) ds.add(new HieuTruong(ma, ten, luong));
            else if (ma.startsWith("HP")) ds.add(new HieuPho(ma, ten, luong));
            else if (ma.startsWith("TG")) ds.add(new ThinhGiang(ma, ten, luong));
            else ds.add(new GiaoVienThuong(ma, ten, luong));
        }
        for (GiaoVien gv : ds) System.out.println(gv);
    }
}
