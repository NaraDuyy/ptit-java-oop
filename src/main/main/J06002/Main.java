package J06002;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class LoaiSanPham06002 {
    private String ma;
    private String ten;
    private long gia1;
    private long gia2;

    public LoaiSanPham06002(String ma, String ten, long gia1, long gia2) {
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

    public long getGia1() {
        return gia1;
    }

    public long getGia2() {
        return gia2;
    }
}

class HoaDon06002 {
    private String maHoaDon;
    private String tenSanPham;
    private long giamGia;
    private long thanhToan;

    public HoaDon06002(String maHoaDon, String tenSanPham, long giamGia, long thanhToan) {
        this.maHoaDon = maHoaDon;
        this.tenSanPham = tenSanPham;
        this.giamGia = giamGia;
        this.thanhToan = thanhToan;
    }

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public long getGiamGia() {
        return giamGia;
    }

    public long getThanhToan() {
        return thanhToan;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soLoai = Integer.parseInt(sc.nextLine().trim());
        Map<String, LoaiSanPham06002> dsLoai = new HashMap<>();
        for (int i = 0; i < soLoai; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long gia1 = Long.parseLong(sc.nextLine().trim());
            long gia2 = Long.parseLong(sc.nextLine().trim());
            dsLoai.put(ma, new LoaiSanPham06002(ma, ten, gia1, gia2));
        }
        int soHoaDon = Integer.parseInt(sc.nextLine().trim());
        List<HoaDon06002> dsHoaDon = new ArrayList<>();
        for (int i = 1; i <= soHoaDon; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            String maGoc = parts[0];
            long soLuong = Long.parseLong(parts[1]);
            LoaiSanPham06002 loai = dsLoai.get(maGoc.substring(0, 2));
            long donGia;
            if (maGoc.charAt(2) == '1') {
                donGia = loai.getGia1();
            } else {
                donGia = loai.getGia2();
            }
            long thanhTien = donGia * soLuong;
            long giamGia = 0;
            if (soLuong >= 150) {
                giamGia = thanhTien * 50 / 100;
            } else if (soLuong >= 100) {
                giamGia = thanhTien * 30 / 100;
            } else if (soLuong >= 50) {
                giamGia = thanhTien * 15 / 100;
            }
            String maHoaDon = String.format("%s-%03d", maGoc, i);
            dsHoaDon.add(new HoaDon06002(maHoaDon, loai.getTen(), giamGia, thanhTien - giamGia));
        }
        dsHoaDon.sort((a, b) -> Long.compare(b.getThanhToan(), a.getThanhToan()));
        for (HoaDon06002 hd : dsHoaDon) {
            System.out.println(hd.getMaHoaDon() + " " + hd.getTenSanPham() + " " + hd.getGiamGia() + " " + hd.getThanhToan());
        }
    }
}
