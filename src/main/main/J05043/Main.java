package J05043;

import java.util.Scanner;

class NhanVien05043 {
    private String ma;
    private String ten;
    private long phuCap;
    private long luongChinh;
    private long tamUng;
    private long conLai;

    public NhanVien05043(String ma, String ten, String chucVu, long luongCoBan, int ngayCong) {
        this.ma = ma;
        this.ten = ten;
        this.phuCap = tinhPhuCap(chucVu);
        this.luongChinh = luongCoBan * ngayCong;
        this.tamUng = tinhTamUng(phuCap + luongChinh);
        this.conLai = phuCap + luongChinh - tamUng;
    }

    private static long tinhPhuCap(String chucVu) {
        switch (chucVu) {
            case "GD":
                return 500;
            case "PGD":
                return 400;
            case "TP":
                return 300;
            case "KT":
                return 250;
            default:
                return 100;
        }
    }

    private static long tinhTamUng(long tong) {
        double v = tong * 2.0 / 3;
        if (v < 25000) {
            return Math.round(v / 1000.0) * 1000;
        }
        return 25000;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", ma, ten, phuCap, luongChinh, tamUng, conLai);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            String chucVu = sc.nextLine().trim();
            long luongCoBan = Long.parseLong(sc.nextLine().trim());
            int ngayCong = Integer.parseInt(sc.nextLine().trim());
            NhanVien05043 nv = new NhanVien05043(String.format("NV%02d", i + 1), ten, chucVu, luongCoBan, ngayCong);
            System.out.println(nv);
        }
    }
}
