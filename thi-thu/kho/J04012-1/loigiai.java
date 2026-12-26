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

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ten = sc.nextLine().trim();
        long luong = Long.parseLong(sc.nextLine().trim());
        int ngay = Integer.parseInt(sc.nextLine().trim());
        String chucVu = sc.nextLine().trim();

        NhanVien nv;
        if (chucVu.equals("GD")) nv = new GiamDoc("NV01", ten, luong, ngay);
        else if (chucVu.equals("PGD")) nv = new PhoGiamDoc("NV01", ten, luong, ngay);
        else if (chucVu.equals("TP")) nv = new TruongPhong("NV01", ten, luong, ngay);
        else nv = new NhanVienThuong("NV01", ten, luong, ngay);

        System.out.println(nv);
    }
}
