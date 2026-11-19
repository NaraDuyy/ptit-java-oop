package J05052;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class DonHang05052 {
    private String tenHang;
    private String ma;
    private long donGia;
    private long soLuong;
    private long giamGia;
    private long thanhTien;

    public DonHang05052(String tenHang, String ma, long donGia, long soLuong) {
        this.tenHang = tenHang;
        this.ma = ma;
        this.donGia = donGia;
        this.soLuong = soLuong;
        long tongGoc = donGia * soLuong;
        if (ma.charAt(4) == '1') {
            giamGia = tongGoc * 50 / 100;
        } else {
            giamGia = tongGoc * 30 / 100;
        }
        thanhTien = tongGoc - giamGia;
    }

    public String getTenHang() {
        return tenHang;
    }

    public String getMa() {
        return ma;
    }

    public String getSoThuTu() {
        return ma.substring(1, 4);
    }

    public long getGiamGia() {
        return giamGia;
    }

    public long getThanhTien() {
        return thanhTien;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d %d", tenHang, ma, getSoThuTu(), giamGia, thanhTien);
    }
}

public class Main {
    private static String docDong(Scanner sc) {
        String s = sc.nextLine().trim();
        while (s.isEmpty()) {
            s = sc.nextLine().trim();
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(docDong(sc));
        List<DonHang05052> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String tenHang = docDong(sc);
            String ma = docDong(sc);
            while (!ma.matches("[A-Z]\\d{3}[12]")) {
                ma = docDong(sc);
            }
            long donGia = Long.parseLong(docDong(sc));
            long soLuong = Long.parseLong(docDong(sc));
            ds.add(new DonHang05052(tenHang, ma, donGia, soLuong));
        }
        for (DonHang05052 dh : ds) {
            System.out.println(dh);
        }
    }
}
