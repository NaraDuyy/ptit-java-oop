package J07027;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sv = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sv.nextLine().trim());
        ArrayList<SinhVien> ds = new ArrayList<>();
        HashMap<String, SinhVien> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String ma = sv.nextLine().trim();
            String ten = sv.nextLine().trim();
            String sdt = sv.nextLine().trim();
            SinhVien s = new SinhVien(ma, ten, sdt);
            ds.add(s);
            map.put(ma, s);
        }
        Scanner bt = new Scanner(new File("BAITAP.in"));
        int m = Integer.parseInt(bt.nextLine().trim());
        ArrayList<String> baiTap = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            baiTap.add(bt.nextLine().trim());
        }
        Scanner nh = new Scanner(new File("NHOM.in"));
        for (int i = 0; i < n; i++) {
            String ma = nh.next();
            int nhom = nh.nextInt();
            SinhVien s = map.get(ma);
            if (s != null) {
                s.setNhom(nhom);
                s.setBaiTap(baiTap.get(nhom - 1));
            }
        }
        Collections.sort(ds);
        for (SinhVien s : ds) {
            System.out.println(s);
        }
        sv.close();
        bt.close();
        nh.close();
    }
}

class SinhVien implements Comparable<SinhVien> {
    private String ma, ten, sdt, baiTap;
    private int nhom;

    public SinhVien(String ma, String ten, String sdt) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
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

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getBaiTap() {
        return baiTap;
    }

    public void setBaiTap(String baiTap) {
        this.baiTap = baiTap;
    }

    public int getNhom() {
        return nhom;
    }

    public void setNhom(int nhom) {
        this.nhom = nhom;
    }

    @Override
    public int compareTo(SinhVien o) {
        return ma.compareTo(o.ma);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + sdt + " " + nhom + " " + baiTap;
    }
}
