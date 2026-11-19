package J05068;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class DonHang05068 {
    private String maDonHang;
    private long soLuong;

    public DonHang05068(String maDonHang, long soLuong) {
        this.maDonHang = maDonHang;
        this.soLuong = soLuong;
    }

    public String getMaDonHang() {
        return maDonHang;
    }

    public long getSoLuong() {
        return soLuong;
    }

    public String getMaHangSanXuat() {
        return maDonHang.substring(maDonHang.length() - 2);
    }

    public long getDonGia() {
        switch (maDonHang.charAt(0)) {
            case 'X':
                return 128000L;
            case 'D':
                return 11200L;
            default:
                return 9700L;
        }
    }

    public long getThueSuatPermille() {
        switch (maDonHang.charAt(0)) {
            case 'X':
                return 30L;
            case 'D':
                return 35L;
            default:
                return 20L;
        }
    }

    public String getTenHang() {
        switch (getMaHangSanXuat()) {
            case "BP":
                return "British Petro";
            case "ES":
                return "Esso";
            case "SH":
                return "Shell";
            case "CA":
                return "Castrol";
            case "MO":
                return "Mobil";
            default:
                return "Trong Nuoc";
        }
    }

    public long getThanhTienGoc() {
        return getDonGia() * soLuong;
    }

    public long getThue() {
        if (getMaHangSanXuat().equals("TN")) {
            return 0L;
        }
        return getThanhTienGoc() * getThueSuatPermille() / 1000L;
    }

    public long getThanhTien() {
        return getThanhTienGoc() + getThue();
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d %d", maDonHang, getTenHang(), getDonGia(), getThue(), getThanhTien());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<DonHang05068> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.next();
            long soLuong = sc.nextLong();
            danhSach.add(new DonHang05068(ma, soLuong));
        }
        danhSach.sort(Comparator.comparingLong(DonHang05068::getThanhTien).reversed());
        for (DonHang05068 dh : danhSach) {
            System.out.println(dh);
        }
    }
}
