package J05049;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class MatHang05049 {
    private String ma;
    private long nhap;
    private long xuat;
    private long donGia;
    private long tien;
    private long thue;

    public MatHang05049(String ma, long nhap) {
        this.ma = ma;
        this.nhap = nhap;
        char dau = ma.charAt(0);
        char cuoi = ma.charAt(ma.length() - 1);
        if (dau == 'A') {
            xuat = (nhap * 6 + 5) / 10;
        } else {
            xuat = (nhap * 7 + 5) / 10;
        }
        if (cuoi == 'Y') {
            donGia = 110000;
        } else {
            donGia = 135000;
        }
        tien = xuat * donGia;
        int phanTram;
        if (dau == 'A') {
            if (cuoi == 'Y') {
                phanTram = 8;
            } else {
                phanTram = 11;
            }
        } else {
            if (cuoi == 'Y') {
                phanTram = 17;
            } else {
                phanTram = 22;
            }
        }
        thue = tien * phanTram / 100;
    }

    public String getMa() {
        return ma;
    }

    public long getNhap() {
        return nhap;
    }

    public long getXuat() {
        return xuat;
    }

    public long getDonGia() {
        return donGia;
    }

    public long getTien() {
        return tien;
    }

    public long getThue() {
        return thue;
    }

    @Override
    public String toString() {
        return String.format("%s %d %d %d %d %d", ma, nhap, xuat, donGia, tien, thue);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<MatHang05049> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.next();
            long nhap = sc.nextLong();
            ds.add(new MatHang05049(ma, nhap));
        }
        String nhom = sc.next();
        ds.sort(Comparator.comparingLong(MatHang05049::getThue).reversed());
        for (MatHang05049 mh : ds) {
            if (mh.getMa().charAt(0) == nhom.charAt(0)) {
                System.out.println(mh);
            }
        }
    }
}
