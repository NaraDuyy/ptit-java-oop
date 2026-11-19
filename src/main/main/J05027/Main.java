package J05027;

import java.util.ArrayList;
import java.util.Scanner;

class GiangVien05027 {
    private String ma;
    private String hoTen;
    private String boMon;

    public GiangVien05027(String ma, String hoTen, String boMon) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.boMon = boMon;
    }

    public String getMa() {
        return ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getBoMon() {
        return boMon;
    }

    public static String vietTat(String s) {
        StringBuilder sb = new StringBuilder();
        for (String tu : s.trim().split("\\s+")) {
            sb.append(Character.toUpperCase(tu.charAt(0)));
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", ma, hoTen, vietTat(boMon));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<GiangVien05027> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String hoTen = sc.nextLine().trim();
            String boMon = sc.nextLine().trim();
            ds.add(new GiangVien05027(String.format("GV%02d", i + 1), hoTen, boMon));
        }
        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String tuKhoa = sc.nextLine().trim();
            System.out.println("DANH SACH GIANG VIEN THEO TU KHOA " + tuKhoa + ":");
            for (GiangVien05027 gv : ds) {
                if (gv.getHoTen().toLowerCase().contains(tuKhoa.toLowerCase())) {
                    System.out.println(gv);
                }
            }
        }
        sc.close();
    }
}
