package J05018;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

class HocSinh05018 {
    private String ma;
    private String hoTen;
    private double diemTrungBinh;
    private String xepLoai;

    public HocSinh05018(String ma, String hoTen, double diemTrungBinh) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.diemTrungBinh = Math.floor(diemTrungBinh * 10 + 0.5 + 1e-9) / 10.0;
        this.xepLoai = phanLoai(this.diemTrungBinh);
    }

    public String getMa() {
        return ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public String getXepLoai() {
        return xepLoai;
    }

    public static String phanLoai(double diem) {
        if (diem >= 9) {
            return "XUAT SAC";
        }
        if (diem >= 8) {
            return "GIOI";
        }
        if (diem >= 7) {
            return "KHA";
        }
        if (diem >= 5) {
            return "TB";
        }
        return "YEU";
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s %s %.1f %s", ma, hoTen, diemTrungBinh, xepLoai);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<HocSinh05018> danhSach = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String hoTen = sc.nextLine().trim();
            String[] diemChu = sc.nextLine().trim().split("\\s+");
            double[] diem = new double[10];
            for (int j = 0; j < 10; j++) {
                diem[j] = Double.parseDouble(diemChu[j]);
            }
            double tong = 2 * diem[0] + 2 * diem[1];
            for (int j = 2; j < 10; j++) {
                tong += diem[j];
            }
            danhSach.add(new HocSinh05018(String.format("HS%02d", i), hoTen, tong / 12));
        }
        danhSach.sort(Comparator.comparingDouble(HocSinh05018::getDiemTrungBinh).reversed()
                .thenComparing(HocSinh05018::getMa));
        for (HocSinh05018 hs : danhSach) {
            System.out.println(hs);
        }
        sc.close();
    }
}
