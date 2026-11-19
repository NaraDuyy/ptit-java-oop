package J07047;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int soLoai = Integer.parseInt(sc.nextLine().trim());
        Map<String, LoaiPhong> dsLoai = new HashMap<>();
        for (int i = 0; i < soLoai; i++) {
            String[] p = sc.nextLine().trim().split("\\s+");
            dsLoai.put(p[0], new LoaiPhong(p[0], p[1], Double.parseDouble(p[2]), Double.parseDouble(p[3])));
        }
        int n = Integer.parseInt(sc.nextLine().trim());
        List<KhachHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String hoTen = sc.nextLine().trim();
            String maPhong = sc.nextLine().trim();
            LocalDate denNgay = parseNgay(sc.nextLine().trim());
            LocalDate diNgay = parseNgay(sc.nextLine().trim());
            LoaiPhong lp = dsLoai.get(String.valueOf(maPhong.charAt(2)));
            long soNgay = Math.max(1, ChronoUnit.DAYS.between(denNgay, diNgay));
            double tienPhong = soNgay * lp.getDonGia();
            double tien = tienPhong + tienPhong * lp.getPhiPhucVu();
            tien = tien * (1 - tyLeGiam(soNgay));
            ds.add(new KhachHang(String.format("KH%02d", i), hoTen, maPhong, soNgay, tien));
        }
        ds.sort((a, b) -> Long.compare(b.getSoNgay(), a.getSoNgay()));
        for (KhachHang kh : ds) {
            System.out.println(kh);
        }
        sc.close();
    }

    static LocalDate parseNgay(String s) {
        String[] p = s.split("/");
        return LocalDate.of(Integer.parseInt(p[2]), Integer.parseInt(p[1]), Integer.parseInt(p[0]));
    }

    static double tyLeGiam(long soNgay) {
        if (soNgay < 10) {
            return 0;
        }
        if (soNgay < 20) {
            return 0.02;
        }
        if (soNgay < 30) {
            return 0.04;
        }
        return 0.06;
    }
}

class LoaiPhong {
    private String kyHieu;
    private String ten;
    private double donGia;
    private double phiPhucVu;

    public LoaiPhong(String kyHieu, String ten, double donGia, double phiPhucVu) {
        this.kyHieu = kyHieu;
        this.ten = ten;
        this.donGia = donGia;
        this.phiPhucVu = phiPhucVu;
    }

    public String getKyHieu() {
        return kyHieu;
    }

    public void setKyHieu(String kyHieu) {
        this.kyHieu = kyHieu;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getPhiPhucVu() {
        return phiPhucVu;
    }

    public void setPhiPhucVu(double phiPhucVu) {
        this.phiPhucVu = phiPhucVu;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s %s %.2f %.2f", kyHieu, ten, donGia, phiPhucVu);
    }
}

class KhachHang {
    private String ma;
    private String hoTen;
    private String maPhong;
    private long soNgay;
    private double tien;

    public KhachHang(String ma, String hoTen, String maPhong, long soNgay, double tien) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.maPhong = maPhong;
        this.soNgay = soNgay;
        this.tien = tien;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public long getSoNgay() {
        return soNgay;
    }

    public void setSoNgay(long soNgay) {
        this.soNgay = soNgay;
    }

    public double getTien() {
        return tien;
    }

    public void setTien(double tien) {
        this.tien = tien;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s %s %s %d %.2f", ma, hoTen, maPhong, soNgay, tien);
    }
}
