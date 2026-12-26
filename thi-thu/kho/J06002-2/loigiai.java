import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class SanPham {
    private String ma, ten;
    private long gia1, gia2;

    public SanPham(String ma, String ten, long gia1, long gia2) {
        this.ma = ma;
        this.ten = ten;
        this.gia1 = gia1;
        this.gia2 = gia2;
    }

    public String getTen() {
        return ten;
    }

    public long getGia(char loai) {
        if (loai == '1') return gia1;
        return gia2;
    }
}

class HoaDon {
    private String ma;
    private SanPham sanPham;
    private long soLuong;

    public HoaDon(String ma, SanPham sanPham, long soLuong) {
        this.ma = ma;
        this.sanPham = sanPham;
        this.soLuong = soLuong;
    }

    public long getThanhTien() {
        return sanPham.getGia(ma.charAt(2)) * soLuong;
    }

    public long getGiamGia() {
        long thanhTien = getThanhTien();
        // buoc 1: giam theo so luong
        long giam = 0;
        if (soLuong >= 150) giam = thanhTien * 50 / 100;
        else if (soLuong >= 100) giam = thanhTien * 30 / 100;
        else if (soLuong >= 50) giam = thanhTien * 15 / 100;
        // buoc 2: giam them 5% so tien con lai
        long conLai = thanhTien - giam;
        if (conLai >= 10000000) giam += conLai * 5 / 100;
        return giam;
    }

    public long getPhaiTra() {
        return getThanhTien() - getGiamGia();
    }

    @Override
    public String toString() {
        return ma + " " + sanPham.getTen() + " " + getGiamGia() + " " + getPhaiTra();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, SanPham> dsSP = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long gia1 = Long.parseLong(sc.nextLine().trim());
            long gia2 = Long.parseLong(sc.nextLine().trim());
            dsSP.put(ma, new SanPham(ma, ten, gia1, gia2));
        }

        int m = Integer.parseInt(sc.nextLine().trim());
        ArrayList<HoaDon> ds = new ArrayList<>();
        for (int i = 1; i <= m; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            SanPham sp = dsSP.get(a[0].substring(0, 2));
            ds.add(new HoaDon(a[0] + String.format("-%03d", i), sp, Long.parseLong(a[1])));
        }

        // sort cua Java giu nguyen thu tu nhap khi bang nhau
        ds.sort(Comparator.comparing(HoaDon::getPhaiTra).reversed());

        long tong = 0;
        for (HoaDon hd : ds) {
            System.out.println(hd);
            tong += hd.getPhaiTra();
        }
        System.out.println("Tong phai tra: " + tong);
    }
}
