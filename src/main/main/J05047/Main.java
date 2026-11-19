package J05047;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class LoHang05047 {
    private String maHang;
    private String tenHang;
    private long soLuong;
    private long donGia;

    public LoHang05047(String maHang, String tenHang, long soLuong, long donGia) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public long getPhanTramChietKhau() {
        if (soLuong > 10) {
            return 5;
        }
        if (soLuong >= 8) {
            return 2;
        }
        if (soLuong >= 5) {
            return 1;
        }
        return 0;
    }

    public long getTienChietKhau() {
        return donGia * soLuong * getPhanTramChietKhau() / 100;
    }

    public long getThanhTien() {
        return donGia * soLuong - getTienChietKhau();
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d", maHang, tenHang, getTienChietKhau(), getThanhTien());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, Integer> demTheoTien = new HashMap<>();
        List<LoHang05047> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String tenHang = sc.nextLine().trim();
            long soLuong = Long.parseLong(sc.nextLine().trim());
            long donGia = Long.parseLong(sc.nextLine().trim());
            String[] tu = tenHang.split("\\s+");
            String tien = "" + Character.toUpperCase(tu[0].charAt(0)) + Character.toUpperCase(tu[1].charAt(0));
            int stt = demTheoTien.getOrDefault(tien, 0) + 1;
            demTheoTien.put(tien, stt);
            ds.add(new LoHang05047(String.format("%s%02d", tien, stt), tenHang, soLuong, donGia));
        }
        ds.sort(Comparator.comparingLong(LoHang05047::getTienChietKhau).reversed());
        for (LoHang05047 lh : ds) {
            System.out.println(lh);
        }
    }
}
