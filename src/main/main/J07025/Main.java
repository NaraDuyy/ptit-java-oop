package J07025;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<KhachHang> ds = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String gioiTinh = sc.nextLine().trim();
            String ngaySinh = sc.nextLine();
            String diaChi = sc.nextLine().trim();
            ds.add(new KhachHang(i, ten, gioiTinh, ngaySinh, diaChi));
        }
        Collections.sort(ds);
        for (KhachHang kh : ds) {
            System.out.println(kh);
        }
        sc.close();
    }
}

class KhachHang implements Comparable<KhachHang> {
    private String ma, ten, gioiTinh, ngaySinh, diaChi;

    public KhachHang(int i, String ten, String gioiTinh, String ngaySinh, String diaChi) {
        this.ma = String.format("KH%03d", i);
        this.ten = chuanHoaTen(ten);
        this.gioiTinh = gioiTinh;
        this.ngaySinh = chuanHoaNgay(ngaySinh);
        this.diaChi = diaChi;
    }

    private static String chuanHoaTen(String s) {
        String[] a = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : a) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    private static String chuanHoaNgay(String s) {
        String[] a = s.trim().split("/");
        return String.format("%02d/%02d/%04d", Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2]));
    }

    private String key() {
        return ngaySinh.substring(6) + ngaySinh.substring(3, 5) + ngaySinh.substring(0, 2);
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

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    @Override
    public int compareTo(KhachHang o) {
        return key().compareTo(o.key());
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + gioiTinh + " " + diaChi + " " + ngaySinh;
    }
}
