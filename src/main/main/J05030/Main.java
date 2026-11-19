package J05030;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class SinhVien05030 {
    private String ma;
    private String ten;
    private String lop;
    private double diem1;
    private double diem2;
    private double diem3;

    public SinhVien05030(String ma, String ten, String lop, double diem1, double diem2, double diem3) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getLop() {
        return lop;
    }

    public double getDiem1() {
        return diem1;
    }

    public double getDiem2() {
        return diem2;
    }

    public double getDiem3() {
        return diem3;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %.1f %.1f %.1f", ma, ten, lop, diem1, diem2, diem3);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<SinhVien05030> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            double d1 = Double.parseDouble(sc.nextLine().trim());
            double d2 = Double.parseDouble(sc.nextLine().trim());
            double d3 = Double.parseDouble(sc.nextLine().trim());
            ds.add(new SinhVien05030(ma, ten, lop, d1, d2, d3));
        }
        ds.sort(Comparator.comparing(SinhVien05030::getMa));
        int stt = 1;
        for (SinhVien05030 sv : ds) {
            System.out.println(stt++ + " " + sv);
        }
        sc.close();
    }
}
