package J07045;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while (n-- > 0) {
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for (LoaiPhong tmp : ds) {
            System.out.println(tmp);
        }
    }
}

class LoaiPhong implements Comparable<LoaiPhong> {
    private String kyHieu;
    private String ten;
    private long donGia;
    private double phiPhucVu;

    public LoaiPhong(String line) {
        String[] a = line.trim().split("\\s+");
        this.kyHieu = a[0];
        this.ten = a[1];
        this.donGia = Long.parseLong(a[2]);
        this.phiPhucVu = Double.parseDouble(a[3]);
    }

    public String getKyHieu() {
        return kyHieu;
    }

    public void setKyHieu(String kyHieu) {
        this.kyHieu = kyHieu;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public long getDonGia() {
        return donGia;
    }

    public void setDonGia(long donGia) {
        this.donGia = donGia;
    }

    public double getPhiPhucVu() {
        return phiPhucVu;
    }

    public void setPhiPhucVu(double phiPhucVu) {
        this.phiPhucVu = phiPhucVu;
    }

    @Override
    public int compareTo(LoaiPhong o) {
        return ten.compareTo(o.ten);
    }

    @Override
    public String toString() {
        return kyHieu + " " + ten + " " + donGia + " " + phiPhucVu;
    }
}
