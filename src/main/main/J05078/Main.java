package J05078;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class NhanVien05078 {
    private String ma;
    private String ten;
    private long luongCoBan;
    private int soNgayCong;

    NhanVien05078(String ma, String ten, long luongCoBan, int soNgayCong) {
        this.ma = ma;
        this.ten = ten;
        this.luongCoBan = luongCoBan;
        this.soNgayCong = soNgayCong;
    }

    String getMa() {
        return ma;
    }

    String getTen() {
        return ten;
    }

    String getMaPhong() {
        return ma.substring(3, 5);
    }

    int getHeSo() {
        int[][] bang = {
            {10, 12, 14, 20},
            {10, 11, 13, 16},
            {9, 10, 12, 14},
            {8, 9, 11, 13}
        };
        int hang = "ABCD".indexOf(ma.charAt(0));
        int namCongTac = Integer.parseInt(ma.substring(1, 3));
        int cot;
        if (namCongTac <= 3) {
            cot = 0;
        } else if (namCongTac <= 8) {
            cot = 1;
        } else if (namCongTac <= 15) {
            cot = 2;
        } else {
            cot = 3;
        }
        return bang[hang][cot];
    }

    long getLuongThang() {
        return luongCoBan * soNgayCong * getHeSo() * 1000L;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d = Integer.parseInt(sc.nextLine().trim());
        Map<String, String> tenPhong = new HashMap<>();
        for (int i = 0; i < d; i++) {
            String line = sc.nextLine().trim();
            int viTri = line.indexOf(' ');
            tenPhong.put(line.substring(0, viTri), line.substring(viTri + 1).trim());
        }
        int n = Integer.parseInt(sc.nextLine().trim());
        NhanVien05078[] ds = new NhanVien05078[n];
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long luongCoBan = Long.parseLong(sc.nextLine().trim());
            int soNgayCong = Integer.parseInt(sc.nextLine().trim());
            ds[i] = new NhanVien05078(ma, ten, luongCoBan, soNgayCong);
        }
        String maPhongCanKe = sc.nextLine().trim();
        System.out.println("Bang luong phong " + tenPhong.get(maPhongCanKe) + ":");
        for (NhanVien05078 nv : ds) {
            if (nv.getMaPhong().equals(maPhongCanKe)) {
                System.out.println(nv.getMa() + " " + nv.getTen() + " " + nv.getLuongThang());
            }
        }
    }
}
