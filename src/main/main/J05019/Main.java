package J05019;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

class TramDo05019 {
    private String ten;
    private int tongPhut;
    private double tongLuong;

    public TramDo05019(String ten) {
        this.ten = ten;
    }

    public void themLanDo(int phut, double luong) {
        tongPhut += phut;
        tongLuong += luong;
    }

    public String getTen() {
        return ten;
    }

    public double luongMuaTrungBinhTrongMotGio() {
        return tongLuong / tongPhut * 60;
    }
}

public class Main {
    private static int chuyenPhut(String gio) {
        String[] hm = gio.split(":");
        return Integer.parseInt(hm[0]) * 60 + Integer.parseInt(hm[1]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, TramDo05019> danhSach = new LinkedHashMap<>();
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            int batDau = chuyenPhut(sc.nextLine().trim());
            int ketThuc = chuyenPhut(sc.nextLine().trim());
            double luong = Double.parseDouble(sc.nextLine().trim());
            int phut = ketThuc - batDau;
            if (phut < 0) {
                phut += 24 * 60;
            }
            danhSach.computeIfAbsent(ten, TramDo05019::new).themLanDo(phut, luong);
        }
        int stt = 1;
        for (TramDo05019 tram : danhSach.values()) {
            System.out.println(String.format(Locale.US, "T%02d %s %.2f", stt, tram.getTen(), tram.luongMuaTrungBinhTrongMotGio()));
            stt++;
        }
        sc.close();
    }
}
