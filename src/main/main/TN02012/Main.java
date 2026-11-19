package TN02012;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class PhongBan12012 {
    private final String ma;
    private final String ten;

    public PhongBan12012(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }
}

class NhanVien12012 {
    private static final int[][] HE_SO = {
        {10, 12, 14, 20},
        {10, 11, 13, 16},
        {9, 10, 12, 14},
        {8, 9, 11, 13}
    };
    private final String ma;
    private final String ten;
    private final long luongCoBan;
    private final int soNgayCong;

    public NhanVien12012(String ma, String ten, long luongCoBan, int soNgayCong) {
        this.ma = ma;
        this.ten = ten;
        this.luongCoBan = luongCoBan;
        this.soNgayCong = soNgayCong;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getMaPhong() {
        return ma.substring(3);
    }

    public int getHeSo() {
        int nhom = "ABCD".indexOf(ma.charAt(0));
        int nam = Integer.parseInt(ma.substring(1, 3));
        int cot;
        if (nam <= 3) {
            cot = 0;
        } else if (nam <= 8) {
            cot = 1;
        } else if (nam <= 15) {
            cot = 2;
        } else {
            cot = 3;
        }
        return HE_SO[nhom][cot];
    }

    public long tinhLuongThang() {
        return luongCoBan * soNgayCong * getHeSo() * 1000L;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = Integer.parseInt(sc.nextLine().trim());
        Map<String, String> phongBan = new HashMap<>();
        for (int i = 0; i < m; i++) {
            String line = sc.nextLine().trim();
            int idx = line.indexOf(' ');
            PhongBan12012 pb = new PhongBan12012(line.substring(0, idx), line.substring(idx + 1).trim());
            phongBan.put(pb.getMa(), pb.getTen());
        }
        int n = Integer.parseInt(sc.nextLine().trim());
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long luongCoBan = Long.parseLong(sc.nextLine().trim());
            int soNgayCong = Integer.parseInt(sc.nextLine().trim());
            NhanVien12012 nv = new NhanVien12012(ma, ten, luongCoBan, soNgayCong);
            out.append(String.format("%s %s %s %d%n", nv.getMa(), nv.getTen(), phongBan.get(nv.getMaPhong()), nv.tinhLuongThang()));
        }
        System.out.print(out);
    }
}
