package J07037;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<DoanhNghiep37> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int soSinhVien = Integer.parseInt(sc.nextLine().trim());
            ds.add(new DoanhNghiep37(ma, ten, soSinhVien));
        }
        sc.close();
        Collections.sort(ds);
        for (DoanhNghiep37 dn : ds) {
            System.out.println(dn);
        }
    }
}

class DoanhNghiep37 implements Comparable<DoanhNghiep37> {
    private String ma;
    private String ten;
    private int soSinhVien;

    public DoanhNghiep37(String ma, String ten, int soSinhVien) {
        this.ma = ma;
        this.ten = ten;
        this.soSinhVien = soSinhVien;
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

    public int getSoSinhVien() {
        return soSinhVien;
    }

    public void setSoSinhVien(int soSinhVien) {
        this.soSinhVien = soSinhVien;
    }

    @Override
    public int compareTo(DoanhNghiep37 o) {
        return ma.compareTo(o.ma);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + soSinhVien;
    }
}
