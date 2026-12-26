import java.util.ArrayList;
import java.util.Comparator;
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

class ToTruong extends GiaoVien {
    public ToTruong(String ma, String ten, long luong) {
        super(ma, ten, luong);
    }

    @Override
    public long getPhuCap() {
        return 600000 + 50000 * getBac();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<GiaoVien> ds = new ArrayList<>();
        int ht = 0, hp = 0; // dem so hieu truong, hieu pho da gap
        for (int i = 1; i <= n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long luong = Long.parseLong(sc.nextLine().trim());

            if (ma.startsWith("HT")) {
                ht++;
                if (ht <= 1) ds.add(new HieuTruong(ma, ten, luong));
            } else if (ma.startsWith("HP")) {
                hp++;
                if (hp <= 2) ds.add(new HieuPho(ma, ten, luong));
            } else if (ma.startsWith("TT")) {
                ds.add(new ToTruong(ma, ten, luong));
            } else {
                ds.add(new GiaoVienThuong(ma, ten, luong));
            }
        }

        // thu nhap giam dan, bang nhau thi giu nguyen thu tu nhap
        ds.sort(Comparator.comparing(GiaoVien::getThuNhap).reversed());
        for (GiaoVien gv : ds) System.out.println(gv);
        System.out.println("So nguoi bi loai: " + (n - ds.size()));
    }
}
