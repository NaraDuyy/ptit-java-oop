package J06007;

import java.util.ArrayList;
import java.util.Scanner;

class GiangVien06007 {
    private String ma;
    private String ten;
    private double tongGioChuan;

    public GiangVien06007(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
        this.tongGioChuan = 0;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public double getTongGioChuan() {
        return tongGioChuan;
    }

    public void congGioChuan(double gio) {
        tongGioChuan += gio;
    }

    @Override
    public String toString() {
        return String.format("%s %.2f", ten, tongGioChuan);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soMonHoc = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < soMonHoc; i++) {
            sc.nextLine();
        }
        int soGiangVien = Integer.parseInt(sc.nextLine().trim());
        ArrayList<GiangVien06007> dsGiangVien = new ArrayList<>();
        for (int i = 0; i < soGiangVien; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+", 2);
            dsGiangVien.add(new GiangVien06007(parts[0], parts[1]));
        }
        int soLop = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < soLop; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            String maGV = parts[0];
            double gioChuan = Double.parseDouble(parts[2]);
            for (GiangVien06007 gv : dsGiangVien) {
                if (gv.getMa().equals(maGV)) {
                    gv.congGioChuan(gioChuan);
                    break;
                }
            }
        }
        for (GiangVien06007 gv : dsGiangVien) {
            System.out.println(gv);
        }
    }
}
