package J05040;

import java.util.Scanner;

class NhanVien05040 {
    private String ma;
    private String ten;
    private long luongThang;
    private long thuong;
    private long phuCap;

    public NhanVien05040(String ma, String ten, long luongNgay, int ngayCong, String chucVu) {
        this.ma = ma;
        this.ten = ten;
        this.luongThang = luongNgay * ngayCong;
        this.thuong = tinhThuong(luongThang, ngayCong);
        this.phuCap = tinhPhuCap(chucVu);
    }

    private static long tinhThuong(long luong, int ngayCong) {
        if (ngayCong >= 25) {
            return luong * 20 / 100;
        }
        if (ngayCong >= 22) {
            return luong * 10 / 100;
        }
        return 0;
    }

    private static long tinhPhuCap(String chucVu) {
        switch (chucVu) {
            case "GD":
                return 250000;
            case "PGD":
                return 200000;
            case "TP":
                return 180000;
            case "NV":
                return 150000;
            default:
                return 0;
        }
    }

    public long getThucLinh() {
        return luongThang + thuong + phuCap;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", ma, ten, luongThang, thuong, phuCap, getThucLinh());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            long luongNgay = Long.parseLong(sc.nextLine().trim());
            int ngayCong = Integer.parseInt(sc.nextLine().trim());
            String chucVu = sc.nextLine().trim();
            NhanVien05040 nv = new NhanVien05040(String.format("NV%02d", i + 1), ten, luongNgay, ngayCong, chucVu);
            System.out.println(nv);
        }
    }
}
