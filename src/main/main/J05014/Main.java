package J05014;

import java.util.ArrayList;
import java.util.Scanner;

class GiaoVien05014 {
    private static final double[] UU_TIEN = {0.0, 2.0, 1.5, 1.0, 0.0};

    private String ma;
    private String ten;
    private String monHoc;
    private double tongDiem;
    private String ketQua;

    public GiaoVien05014(String ma, String ten, String maXetTuyen, double tinHoc, double chuyenMon) {
        this.ma = ma;
        this.ten = ten;
        this.monHoc = layMonHoc(maXetTuyen.charAt(0));
        double uuTien = UU_TIEN[maXetTuyen.charAt(1) - '0'];
        this.tongDiem = tinHoc * 2 + chuyenMon + uuTien;
        if (tongDiem >= 18) {
            this.ketQua = "TRUNG TUYEN";
        } else {
            this.ketQua = "LOAI";
        }
    }

    private static String layMonHoc(char c) {
        if (c == 'A') {
            return "TOAN";
        }
        if (c == 'B') {
            return "LY";
        }
        return "HOA";
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getMonHoc() {
        return monHoc;
    }

    public double getTongDiem() {
        return tongDiem;
    }

    public String getKetQua() {
        return ketQua;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %.1f %s", ma, ten, monHoc, tongDiem, ketQua);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<GiaoVien05014> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine().trim();
            String maXetTuyen = sc.nextLine().trim();
            double tinHoc = Double.parseDouble(sc.nextLine().trim());
            double chuyenMon = Double.parseDouble(sc.nextLine().trim());
            ds.add(new GiaoVien05014(String.format("GV%02d", i), ten, maXetTuyen, tinHoc, chuyenMon));
        }
        ds.sort((a, b) -> Double.compare(b.getTongDiem(), a.getTongDiem()));
        for (GiaoVien05014 gv : ds) {
            System.out.println(gv);
        }
    }
}
