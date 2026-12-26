import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

// Lop cha: nhan vien binh thuong, phu cap 100
class NhanVien {
    protected String ma, ten;
    protected long luongCoBan;
    protected int ngayCong;

    public NhanVien(String ma, String ten, long luongCoBan, int ngayCong) {
        this.ma = ma;
        this.ten = ten;
        this.luongCoBan = luongCoBan;
        this.ngayCong = ngayCong;
    }

    // Lop con ghi de neu phu cap khac 100
    public long getPhuCap() {
        return 100;
    }

    public long getLuongChinh() {
        return luongCoBan * ngayCong;
    }

    public long getTamUng() {
        double x = (getPhuCap() + getLuongChinh()) * 2.0 / 3;
        if (x < 25000) return Math.round(x / 1000) * 1000;
        return 25000;
    }

    public long getConLai() {
        return getPhuCap() + getLuongChinh() - getTamUng();
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + getPhuCap() + " " + getLuongChinh() + " " + getTamUng() + " " + getConLai();
    }
}

class GiamDoc extends NhanVien {
    public GiamDoc(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public long getPhuCap() {
        return 500;
    }
}

class PhoGiamDoc extends NhanVien {
    public PhoGiamDoc(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public long getPhuCap() {
        return 400;
    }
}

class TruongPhong extends NhanVien {
    public TruongPhong(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public long getPhuCap() {
        return 300;
    }
}

class KeToan extends NhanVien {
    public KeToan(String ma, String ten, long luongCoBan, int ngayCong) {
        super(ma, ten, luongCoBan, ngayCong);
    }

    @Override
    public long getPhuCap() {
        return 250;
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
            String chucVu = sc.nextLine().trim();
            long luong = Long.parseLong(sc.nextLine().trim());
            int ngay = Integer.parseInt(sc.nextLine().trim());

            if (chucVu.equals("GD")) ds.add(new GiamDoc(ma, ten, luong, ngay));
            else if (chucVu.equals("PGD")) ds.add(new PhoGiamDoc(ma, ten, luong, ngay));
            else if (chucVu.equals("TP")) ds.add(new TruongPhong(ma, ten, luong, ngay));
            else if (chucVu.equals("KT")) ds.add(new KeToan(ma, ten, luong, ngay));
            else ds.add(new NhanVien(ma, ten, luong, ngay));
        }

        // con lai giam dan, bang nhau thi giu nguyen thu tu ma tang dan
        ds.sort(Comparator.comparing(NhanVien::getConLai).reversed());

        long tong = 0;
        for (NhanVien nv : ds) {
            System.out.println(nv);
            tong += nv.getTamUng();
        }
        System.out.println("Tong tam ung: " + tong);
    }
}
