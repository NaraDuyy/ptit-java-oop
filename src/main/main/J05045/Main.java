package J05045;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class NhanVien05045 {
    private String ma;
    private String hoTen;
    private String chucVu;
    private long luongCoBan;
    private int ngayCong;

    public NhanVien05045(String ma, String hoTen, String chucVu, long luongCoBan, int ngayCong) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.chucVu = chucVu;
        this.luongCoBan = luongCoBan;
        this.ngayCong = ngayCong;
    }

    public String getMa() {
        return ma;
    }

    public long getPhuCap() {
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

    public long getLuongChinh() {
        return luongCoBan * ngayCong;
    }

    public long getThuNhap() {
        return getPhuCap() + getLuongChinh();
    }

    public long getTamUng() {
        double x = getThuNhap() * 2.0 / 3;
        if (x < 25000) {
            return Math.round(x / 1000) * 1000;
        }
        return 25000;
    }

    public long getConLai() {
        return getThuNhap() - getTamUng();
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d %d %d", ma, hoTen, getPhuCap(), getLuongChinh(), getTamUng(), getConLai());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<NhanVien05045> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String hoTen = sc.nextLine().trim();
            String chucVu = sc.nextLine().trim();
            long luongCoBan = Long.parseLong(sc.nextLine().trim());
            int ngayCong = Integer.parseInt(sc.nextLine().trim());
            ds.add(new NhanVien05045(String.format("NV%02d", i), hoTen, chucVu, luongCoBan, ngayCong));
        }
        ds.sort(Comparator.comparingLong(NhanVien05045::getThuNhap).reversed().thenComparing(NhanVien05045::getMa));
        for (NhanVien05045 nv : ds) {
            System.out.println(nv);
        }
    }
}
