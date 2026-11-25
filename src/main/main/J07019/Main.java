package J07019;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        List<String> dongSanPham = docDong("DATA1.in");
        Map<String, SanPham> dsSanPham = new HashMap<>();
        int m = Integer.parseInt(dongSanPham.get(0));
        for (int i = 0; i < m; i++) {
            int pos = 1 + i * 4;
            SanPham sp = new SanPham(dongSanPham.get(pos), dongSanPham.get(pos + 1), Long.parseLong(dongSanPham.get(pos + 2)), Long.parseLong(dongSanPham.get(pos + 3)));
            dsSanPham.put(sp.getMa(), sp);
        }
        List<String> dongHoaDon = docDong("DATA2.in");
        int k = Integer.parseInt(dongHoaDon.get(0));
        for (int i = 1; i <= k; i++) {
            String[] a = dongHoaDon.get(i).split("\\s+");
            HoaDon hd = new HoaDon(String.format("%s-%03d", a[0], i), dsSanPham.get(a[0].substring(0, 2)), a[0].charAt(2), Integer.parseInt(a[1]));
            System.out.println(hd);
        }
    }

    static List<String> docDong(String ten) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(ten));
        List<String> ds = new ArrayList<>();
        while (sc.hasNextLine()) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                ds.add(s);
            }
        }
        sc.close();
        return ds;
    }
}

class SanPham {
    private final String ma;
    private final String ten;
    private final long giaLoai1;
    private final long giaLoai2;

    public SanPham(String ma, String ten, long giaLoai1, long giaLoai2) {
        this.ma = ma;
        this.ten = ten;
        this.giaLoai1 = giaLoai1;
        this.giaLoai2 = giaLoai2;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public long getGia(char loai) {
        if (loai == '1') {
            return giaLoai1;
        }
        return giaLoai2;
    }
}

class HoaDon {
    private final String ma;
    private final SanPham sanPham;
    private final long donGia;
    private final int soLuong;

    public HoaDon(String ma, SanPham sanPham, char loai, int soLuong) {
        this.ma = ma;
        this.sanPham = sanPham;
        this.donGia = sanPham.getGia(loai);
        this.soLuong = soLuong;
    }

    public long thanhTien() {
        return donGia * soLuong;
    }

    public int tyLeGiamGia() {
        if (soLuong >= 150) {
            return 50;
        }
        if (soLuong >= 100) {
            return 30;
        }
        if (soLuong >= 50) {
            return 15;
        }
        return 0;
    }

    public long soTienGiam() {
        return thanhTien() * tyLeGiamGia() / 100;
    }

    public long soTienPhaiTra() {
        return thanhTien() - soTienGiam();
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d", ma, sanPham.getTen(), soTienGiam(), soTienPhaiTra());
    }
}
