package J06009;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner skh = new Scanner(new File("KH.in"));
        int n = Integer.parseInt(skh.nextLine().trim());
        ArrayList<KhachHang06009> dsKH = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = skh.nextLine().trim();
            String gioiTinh = skh.nextLine().trim();
            String ngaySinh = skh.nextLine().trim();
            String diaChi = skh.nextLine().trim();
            dsKH.add(new KhachHang06009(String.format("KH%03d", i), ten, gioiTinh, ngaySinh, diaChi));
        }
        skh.close();

        Scanner smh = new Scanner(new File("MH.in"));
        int m = Integer.parseInt(smh.nextLine().trim());
        ArrayList<MatHang06009> dsMH = new ArrayList<>();
        for (int i = 1; i <= m; i++) {
            String ten = smh.nextLine().trim();
            String donVi = smh.nextLine().trim();
            long giaMua = Long.parseLong(smh.nextLine().trim());
            long giaBan = Long.parseLong(smh.nextLine().trim());
            dsMH.add(new MatHang06009(String.format("MH%03d", i), ten, donVi, giaMua, giaBan));
        }
        smh.close();

        Scanner shd = new Scanner(new File("HD.in"));
        int k = Integer.parseInt(shd.nextLine().trim());
        for (int i = 1; i <= k; i++) {
            String[] parts = shd.nextLine().trim().split("\\s+");
            KhachHang06009 kh = null;
            for (KhachHang06009 x : dsKH) {
                if (x.getMa().equals(parts[0])) {
                    kh = x;
                    break;
                }
            }
            MatHang06009 mh = null;
            for (MatHang06009 x : dsMH) {
                if (x.getMa().equals(parts[1])) {
                    mh = x;
                    break;
                }
            }
            int soLuong = Integer.parseInt(parts[2]);
            HoaDon06009 hd = new HoaDon06009(String.format("HD%03d", i), kh, mh, soLuong);
            System.out.println(hd);
        }
        shd.close();
    }
}

class KhachHang06009 {
    private String ma;
    private String ten;
    private String gioiTinh;
    private String ngaySinh;
    private String diaChi;

    public KhachHang06009(String ma, String ten, String gioiTinh, String ngaySinh, String diaChi) {
        this.ma = ma;
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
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

class MatHang06009 {
    private String ma;
    private String ten;
    private String donVi;
    private long giaMua;
    private long giaBan;

    public MatHang06009(String ma, String ten, String donVi, long giaMua, long giaBan) {
        this.ma = ma;
        this.ten = ten;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getDonVi() {
        return donVi;
    }

    public long getGiaMua() {
        return giaMua;
    }

    public long getGiaBan() {
        return giaBan;
    }
}

class HoaDon06009 {
    private String ma;
    private KhachHang06009 khachHang;
    private MatHang06009 matHang;
    private int soLuong;

    public HoaDon06009(String ma, KhachHang06009 khachHang, MatHang06009 matHang, int soLuong) {
        this.ma = ma;
        this.khachHang = khachHang;
        this.matHang = matHang;
        this.soLuong = soLuong;
    }

    public long getThanhTien() {
        return matHang.getGiaBan() * soLuong;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %s %d %d %d %d", ma, khachHang.getTen(), khachHang.getDiaChi(),
                matHang.getTen(), matHang.getDonVi(), matHang.getGiaMua(), matHang.getGiaBan(), soLuong,
                getThanhTien());
    }
}
