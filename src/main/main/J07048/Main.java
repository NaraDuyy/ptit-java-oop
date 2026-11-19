package J07048;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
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

    public String getMa() {
        return ma;
    }

    public long getGia() {
        return gia;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + gia + " " + baoHanh;
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SANPHAM.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<SanPham> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long gia = Long.parseLong(sc.nextLine().trim());
            int baoHanh = Integer.parseInt(sc.nextLine().trim());
            ds.add(new SanPham(ma, ten, gia, baoHanh));
        }
        ds.sort((a, b) -> {
            if (a.getGia() != b.getGia()) {
                return Long.compare(b.getGia(), a.getGia());
            }
            return a.getMa().compareTo(b.getMa());
        });
        for (SanPham sp : ds) {
            System.out.println(sp);
        }
        sc.close();
    }
}
