package J04015;

import java.util.Scanner;

// Lop cha: phan chung cua moi giao vien
abstract class GiaoVien {
    protected String ma, ten;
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

    @Override
    public String toString() {
        return ma + " " + ten + " " + getBac() + " " + getPhuCap() + " " + getThuNhap();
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

public class KeThua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ma = sc.nextLine().trim();
        String ten = sc.nextLine().trim();
        long luong = Long.parseLong(sc.nextLine().trim());

        GiaoVien gv;
        if (ma.startsWith("HT")) gv = new HieuTruong(ma, ten, luong);
        else if (ma.startsWith("HP")) gv = new HieuPho(ma, ten, luong);
        else gv = new GiaoVienThuong(ma, ten, luong);

        System.out.println(gv);
    }
}
