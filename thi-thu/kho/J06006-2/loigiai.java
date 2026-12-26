import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class KhachHang {
    private String ma, ten, gioiTinh, ngaySinh, diaChi;

    public KhachHang(String ma, String ten, String gioiTinh, String ngaySinh, String diaChi) {
        this.ma = ma;
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }

    public String getTen() {
        return ten;
    }

    public String getDiaChi() {
        return diaChi;
    }
}

class MatHang {
    private String ma, ten, donVi;
    private long giaMua, giaBan;

    public MatHang(String ma, String ten, String donVi, long giaMua, long giaBan) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public String getTen() {
        return ten;
    }

    public long getGiaMua() {
        return giaMua;
    }

    public long getGiaBan() {
        return giaBan;
    }
}

class HoaDon {
    private String ma;
    private KhachHang kh;
    private MatHang mh;
    private long soLuong;

    public HoaDon(String ma, KhachHang kh, MatHang mh, long soLuong) {
        this.ma = ma;
        this.kh = kh;
        this.mh = mh;
        this.soLuong = soLuong;
    }

    public String getMa() {
        return ma;
    }

    public long getThanhTien() {
        long tien = soLuong * mh.getGiaBan();
        if (soLuong >= 100) tien = tien * 95 / 100; // giam 5%
        return tien;
    }

    public long getLoiNhuan() {
        return getThanhTien() - soLuong * mh.getGiaMua();
    }

    @Override
    public String toString() {
        return ma + " " + kh.getTen() + " " + kh.getDiaChi() + " " + mh.getTen() + " "
                + soLuong + " " + getThanhTien() + " " + getLoiNhuan();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, KhachHang> dsKH = new HashMap<>();
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= n; i++) {
            String ma = String.format("KH%03d", i);
            String ten = sc.nextLine().trim();
            String gioiTinh = sc.nextLine().trim();
            String ngaySinh = sc.nextLine().trim();
            String diaChi = sc.nextLine().trim();
            dsKH.put(ma, new KhachHang(ma, ten, gioiTinh, ngaySinh, diaChi));
        }

        HashMap<String, MatHang> dsMH = new HashMap<>();
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= m; i++) {
            String ma = String.format("MH%03d", i);
            String ten = sc.nextLine().trim();
            String donVi = sc.nextLine().trim();
            long giaMua = Long.parseLong(sc.nextLine().trim());
            long giaBan = Long.parseLong(sc.nextLine().trim());
            dsMH.put(ma, new MatHang(ma, ten, donVi, giaMua, giaBan));
        }

        ArrayList<HoaDon> ds = new ArrayList<>();
        int k = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= k; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            ds.add(new HoaDon(String.format("HD%03d", i), dsKH.get(a[0]), dsMH.get(a[1]), Long.parseLong(a[2])));
        }

        ds.sort(Comparator.comparing(HoaDon::getLoiNhuan).reversed().thenComparing(HoaDon::getMa));

        int dem = 0;
        for (HoaDon hd : ds) {
            System.out.println(hd);
            if (hd.getLoiNhuan() < 0) dem++;
        }
        System.out.println("So hoa don lo: " + dem);
    }
}
