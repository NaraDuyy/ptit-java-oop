package J07049;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class SanPham {
    private String ma;
    private String ten;
    private long gia;
    private int baoHanh;

    public SanPham(String ma, String ten, long gia, int baoHanh) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
        this.baoHanh = baoHanh;
    }

    public long getGia() {
        return gia;
    }

    public int getBaoHanh() {
        return baoHanh;
    }
}

class KhachHang {
    private String ma;
    private String hoTen;
    private String diaChi;
    private String maSp;
    private long tien;
    private LocalDate hetHan;

    public KhachHang(String ma, String hoTen, String diaChi, String maSp, long tien, LocalDate hetHan) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.maSp = maSp;
        this.tien = tien;
        this.hetHan = hetHan;
    }

    public String getMa() {
        return ma;
    }

    public LocalDate getHetHan() {
        return hetHan;
    }

    @Override
    public String toString() {
        return ma + " " + hoTen + " " + diaChi + " " + maSp + " " + tien + " "
                + hetHan.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MUAHANG.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, SanPham> dsSp = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long gia = Long.parseLong(sc.nextLine().trim());
            int baoHanh = Integer.parseInt(sc.nextLine().trim());
            dsSp.put(ma, new SanPham(ma, ten, gia, baoHanh));
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        List<KhachHang> ds = new ArrayList<>();
        for (int i = 1; i <= m; i++) {
            String hoTen = sc.nextLine().trim();
            String diaChi = sc.nextLine().trim();
            String maSp = sc.nextLine().trim();
            long soLuong = Long.parseLong(sc.nextLine().trim());
            LocalDate ngayMua = LocalDate.parse(sc.nextLine().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            SanPham sp = dsSp.get(maSp);
            ds.add(new KhachHang(String.format("KH%02d", i), hoTen, diaChi, maSp, soLuong * sp.getGia(),
                    ngayMua.plusMonths(sp.getBaoHanh())));
        }
        ds.sort((a, b) -> {
            int c = a.getHetHan().compareTo(b.getHetHan());
            if (c != 0) {
                return c;
            }
            return a.getMa().compareTo(b.getMa());
        });
        for (KhachHang kh : ds) {
            System.out.println(kh);
        }
        sc.close();
    }
}
