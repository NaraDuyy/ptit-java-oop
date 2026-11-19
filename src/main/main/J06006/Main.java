package J06006;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class KhachHang06006 {
    private String maKhachHang;
    private String tenKhachHang;
    private String gioiTinh;
    private String ngaySinh;
    private String diaChi;

    public KhachHang06006(String maKhachHang, String tenKhachHang, String gioiTinh, String ngaySinh, String diaChi) {
        this.maKhachHang = maKhachHang;
        this.tenKhachHang = tenKhachHang;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }

    public String getMaKhachHang() {
        return maKhachHang;
    }

    public String getTenKhachHang() {
        return tenKhachHang;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }
}

class MatHang06006 {
    private String maMatHang;
    private String tenMatHang;
    private String donViTinh;
    private long giaMua;
    private long giaBan;

    public MatHang06006(String maMatHang, String tenMatHang, String donViTinh, long giaMua, long giaBan) {
        this.maMatHang = maMatHang;
        this.tenMatHang = tenMatHang;
        this.donViTinh = donViTinh;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public String getMaMatHang() {
        return maMatHang;
    }

    public String getTenMatHang() {
        return tenMatHang;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public long getGiaMua() {
        return giaMua;
    }

    public long getGiaBan() {
        return giaBan;
    }
}

class HoaDon06006 {
    private String maHoaDon;
    private KhachHang06006 khachHang;
    private MatHang06006 matHang;
    private long soLuong;

    public HoaDon06006(String maHoaDon, KhachHang06006 khachHang, MatHang06006 matHang, long soLuong) {
        this.maHoaDon = maHoaDon;
        this.khachHang = khachHang;
        this.matHang = matHang;
        this.soLuong = soLuong;
    }

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public KhachHang06006 getKhachHang() {
        return khachHang;
    }

    public MatHang06006 getMatHang() {
        return matHang;
    }

    public long getSoLuong() {
        return soLuong;
    }

    public long getThanhTien() {
        return soLuong * matHang.getGiaBan();
    }

    public long getLoiNhuan() {
        return soLuong * (matHang.getGiaBan() - matHang.getGiaMua());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<KhachHang06006> dsKhachHang = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String gioiTinh = sc.nextLine().trim();
            String ngaySinh = sc.nextLine().trim();
            String diaChi = sc.nextLine().trim();
            dsKhachHang.add(new KhachHang06006(String.format("KH%03d", i), ten, gioiTinh, ngaySinh, diaChi));
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        List<MatHang06006> dsMatHang = new ArrayList<>();
        for (int i = 1; i <= m; i++) {
            String ten = sc.nextLine().trim();
            String donVi = sc.nextLine().trim();
            long giaMua = Long.parseLong(sc.nextLine().trim());
            long giaBan = Long.parseLong(sc.nextLine().trim());
            dsMatHang.add(new MatHang06006(String.format("MH%03d", i), ten, donVi, giaMua, giaBan));
        }
        int k = Integer.parseInt(sc.nextLine().trim());
        List<HoaDon06006> dsHoaDon = new ArrayList<>();
        for (int i = 1; i <= k; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            KhachHang06006 kh = dsKhachHang.get(Integer.parseInt(parts[0].substring(2)) - 1);
            MatHang06006 mh = dsMatHang.get(Integer.parseInt(parts[1].substring(2)) - 1);
            long soLuong = Long.parseLong(parts[2]);
            dsHoaDon.add(new HoaDon06006(String.format("HD%03d", i), kh, mh, soLuong));
        }
        dsHoaDon.sort((a, b) -> Long.compare(b.getLoiNhuan(), a.getLoiNhuan()));
        for (HoaDon06006 hd : dsHoaDon) {
            KhachHang06006 kh = hd.getKhachHang();
            MatHang06006 mh = hd.getMatHang();
            System.out.println(hd.getMaHoaDon() + " " + kh.getTenKhachHang() + " " + kh.getDiaChi() + " "
                    + mh.getTenMatHang() + " " + hd.getSoLuong() + " " + hd.getThanhTien() + " " + hd.getLoiNhuan());
        }
    }
}
