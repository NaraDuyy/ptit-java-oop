package J05025;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class GiangVien05025 {
    private String ma;
    private String hoTen;
    private String boMon;

    public GiangVien05025(String ma, String hoTen, String boMon) {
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

    public String getTen() {
        String[] tu = hoTen.trim().split("\\s+");
        return tu[tu.length - 1];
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
        ArrayList<GiangVien05025> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String hoTen = sc.nextLine().trim();
            String boMon = sc.nextLine().trim();
            ds.add(new GiangVien05025(String.format("GV%02d", i + 1), hoTen, boMon));
        }
        Collections.sort(ds, (a, b) -> {
            int c = a.getTen().compareTo(b.getTen());
            if (c != 0) {
                return c;
            }
            return a.getMa().compareTo(b.getMa());
        });
        for (GiangVien05025 gv : ds) {
            System.out.println(gv);
        }
        sc.close();
    }
}
