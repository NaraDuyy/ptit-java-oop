package J05062;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class SinhVien05062 {
    private String ten;
    private double tbc;
    private double renLuyen;
    private String hocBong;

    public SinhVien05062(String ten, double tbc, double renLuyen) {
        this.ten = ten;
        this.tbc = tbc;
        this.renLuyen = renLuyen;
        this.hocBong = xacDinhHocBong(tbc, renLuyen);
    }

    public static String xacDinhHocBong(double tbc, double rl) {
        if (tbc >= 3.6 && rl >= 90) {
            return "XUATSAC";
        }
        if (tbc >= 3.2 && rl >= 80) {
            return "GIOI";
        }
        if (tbc >= 2.5 && rl >= 70) {
            return "KHA";
        }
        return "KHONG";
    }

    public String getTen() {
        return ten;
    }

    public double getTbc() {
        return tbc;
    }

    public String getHocBong() {
        return hocBong;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.nextLine();
        List<SinhVien05062> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            double tbc = sc.nextDouble();
            double rl = sc.nextDouble();
            sc.nextLine();
            ds.add(new SinhVien05062(ten, tbc, rl));
        }
        List<SinhVien05062> dat = new ArrayList<>();
        for (SinhVien05062 sv : ds) {
            if (!sv.getHocBong().equals("KHONG")) {
                dat.add(sv);
            }
        }
        dat.sort(Comparator.comparingDouble(SinhVien05062::getTbc).reversed());
        double nguong;
        if (m <= 0) {
            nguong = Double.MAX_VALUE;
        } else if (dat.size() <= m) {
            nguong = 0.0;
        } else {
            nguong = dat.get(m - 1).getTbc();
        }
        for (SinhVien05062 sv : ds) {
            boolean duocNhan = !sv.getHocBong().equals("KHONG") && sv.getTbc() >= nguong;
            String ketQua;
            if (duocNhan) {
                ketQua = sv.getHocBong();
            } else {
                ketQua = "KHONG";
            }
            System.out.println(sv.getTen() + ": " + ketQua);
        }
    }
}
