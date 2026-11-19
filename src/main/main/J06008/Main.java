package J06008;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class GiangVien06008 {
    private String ma;
    private String ten;

    public GiangVien06008(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }
}

class LopHocPhan06008 {
    private String maGV;
    private String maMon;
    private double gioChuan;

    public LopHocPhan06008(String maGV, String maMon, double gioChuan) {
        this.maGV = maGV;
        this.maMon = maMon;
        this.gioChuan = gioChuan;
    }

    public String getMaGV() {
        return maGV;
    }

    public String getMaMon() {
        return maMon;
    }

    public double getGioChuan() {
        return gioChuan;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soMonHoc = Integer.parseInt(sc.nextLine().trim());
        HashMap<String, String> tenMon = new HashMap<>();
        for (int i = 0; i < soMonHoc; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+", 2);
            tenMon.put(parts[0], parts[1]);
        }
        int soGiangVien = Integer.parseInt(sc.nextLine().trim());
        ArrayList<GiangVien06008> dsGiangVien = new ArrayList<>();
        for (int i = 0; i < soGiangVien; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+", 2);
            dsGiangVien.add(new GiangVien06008(parts[0], parts[1]));
        }
        int soLop = Integer.parseInt(sc.nextLine().trim());
        ArrayList<LopHocPhan06008> dsLop = new ArrayList<>();
        for (int i = 0; i < soLop; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            dsLop.add(new LopHocPhan06008(parts[0], parts[1], Double.parseDouble(parts[2])));
        }
        String maCanThongKe = sc.nextLine().trim();
        GiangVien06008 canThongKe = null;
        for (GiangVien06008 gv : dsGiangVien) {
            if (gv.getMa().equals(maCanThongKe)) {
                canThongKe = gv;
                break;
            }
        }
        if (canThongKe == null) {
            return;
        }
        System.out.println("Giang vien: " + canThongKe.getTen());
        double tong = 0;
        for (LopHocPhan06008 lop : dsLop) {
            if (lop.getMaGV().equals(maCanThongKe)) {
                System.out.println(tenMon.get(lop.getMaMon()) + " " + lop.getGioChuan());
                tong += lop.getGioChuan();
            }
        }
        System.out.println(String.format("Tong: %.2f", tong));
    }
}
