import java.util.ArrayList;
import java.util.Scanner;

// Lop cha: phan chung cua moi nhan vien
abstract class NhanVien {
    protected String ma;
    protected String ten;
    protected long luongCoBan;
    protected int ngayCong;

    public NhanVien(String ma, String ten, long luongCoBan, int ngayCong) {
        this.ma = ma;
        this.ten = ten;
        this.luongCoBan = luongCoBan;
        this.ngayCong = ngayCong;
    }

    // Moi lop con tu viet
    public abstract long getPhuCap();

    public long getLuongThang() {
        return luongCoBan * ngayCong;
    }

    public long getThuong() {
        if (ngayCong >= 25) return getLuongThang() * 20 / 100;
        if (ngayCong >= 22) return getLuongThang() * 10 / 100;
        return 0;
    }

    public long getThuNhap() {
        return getLuongThang() + getThuong() + getPhuCap();
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getLuongThang() + " " + getThuong() + " " + getPhuCap() + " " + getThuNhap();
    }
}

class GiamDoc extends NhanVien {
    public GiamDoc(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public long getPhuCap() {
        return 250000;
    }
}

class PhoGiamDoc extends NhanVien {
    public PhoGiamDoc(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public long getPhuCap() {
        return 200000;
    }
}

class TruongPhong extends NhanVien {
    public TruongPhong(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public long getPhuCap() {
        return 180000;
    }
}

class NhanVienThuong extends NhanVien {
    public NhanVienThuong(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public long getPhuCap() {
        return 150000;
    }
}

// Thuc tap sinh: ghi de ca luong thang va thuong
class ThucTapSinh extends NhanVien {
    public ThucTapSinh(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public long getPhuCap() {
        return 50000;
    }

    @Override
    public long getLuongThang() {
        return luongCoBan * ngayCong * 80 / 100;
    }

    @Override
    public long getThuong() {
        return 0;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<NhanVien> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ma = String.format("NV%02d", i);
            String ten = sc.nextLine().trim();
            long luong = Long.parseLong(sc.nextLine().trim());
            int ngay = Integer.parseInt(sc.nextLine().trim());
            String chucVu = sc.nextLine().trim();

            if (chucVu.equals("GD")) ds.add(new GiamDoc(ma, ten, luong, ngay));
            else if (chucVu.equals("PGD")) ds.add(new PhoGiamDoc(ma, ten, luong, ngay));
            else if (chucVu.equals("TP")) ds.add(new TruongPhong(ma, ten, luong, ngay));
            else if (chucVu.equals("TS")) ds.add(new ThucTapSinh(ma, ten, luong, ngay));
            else ds.add(new NhanVienThuong(ma, ten, luong, ngay));
        }

        long tong = 0;
        for (NhanVien nv : ds) {
            System.out.println(nv);
            tong += nv.getThuNhap();
        }
        System.out.println("Tong thu nhap: " + tong);
    }
}
