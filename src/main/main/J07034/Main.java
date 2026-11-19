package J07034;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<MonHoc34> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int soTinChi = Integer.parseInt(sc.nextLine().trim());
            ds.add(new MonHoc34(ma, ten, soTinChi));
        }
        sc.close();
        Collections.sort(ds);
        for (MonHoc34 mh : ds) {
            System.out.println(mh);
        }
    }
}

class MonHoc34 implements Comparable<MonHoc34> {
    private String ma;
    private String ten;
    private int soTinChi;

    public MonHoc34(String ma, String ten, int soTinChi) {
        this.ma = ma;
        this.ten = ten;
        this.soTinChi = soTinChi;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    @Override
    public int compareTo(MonHoc34 o) {
        return ten.compareTo(o.ten);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + soTinChi;
    }
}
