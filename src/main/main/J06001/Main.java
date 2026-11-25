package J06001;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class LoaiSanPham06001 {
    private String ma;
    private String ten;
    private long gia1;
    private long gia2;

    public LoaiSanPham06001(String ma, String ten, long gia1, long gia2) {
        this.ma = ma;
        this.ten = ten;
        this.gia1 = gia1;
        this.gia2 = gia2;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public long getGia(char loai) {
        if (loai == '1') {
            return gia1;
        }
        return gia2;
    }
}

public class Main {
    private static String dong(Scanner sc) {
        String s;
        do {
            s = sc.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(dong(sc));
        List<LoaiSanPham06001> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = dong(sc);
            String ten = dong(sc);
            long gia1 = Long.parseLong(dong(sc));
            long gia2 = Long.parseLong(dong(sc));
            danhSach.add(new LoaiSanPham06001(ma, ten, gia1, gia2));
        }
        int m = Integer.parseInt(dong(sc));
        for (int i = 1; i <= m; i++) {
            String[] p = dong(sc).split("\\s+");
            String maHd = p[0];
            int soLuong = Integer.parseInt(p[1]);
            String loai = maHd.substring(0, 2);
            char mucGia = maHd.charAt(2);
            String ten = "";
            long donGia = 0;
            for (LoaiSanPham06001 lsp : danhSach) {
                if (lsp.getMa().equals(loai)) {
                    ten = lsp.getTen();
                    donGia = lsp.getGia(mucGia);
                    break;
                }
            }
            long thanhTien = donGia * soLuong;
            int phanTram = 0;
            if (soLuong >= 150) {
                phanTram = 50;
            } else if (soLuong >= 100) {
                phanTram = 30;
            } else if (soLuong >= 50) {
                phanTram = 15;
            }
            long giamGia = thanhTien * phanTram / 100;
            System.out.println(String.format("%s-%03d %s %d %d", maHd, i, ten, giamGia, thanhTien - giamGia));
        }
    }
}
