package J05059;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class ThiSinh05059 {
    private String maTs;
    private String hoTen;
    private int diemUuTien;
    private int diemXetTuyen;

    public ThiSinh05059(String maTs, String hoTen, int diemUuTien, int diemXetTuyen) {
        this.maTs = maTs;
        this.hoTen = hoTen;
        this.diemUuTien = diemUuTien;
        this.diemXetTuyen = diemXetTuyen;
    }

    public String getMaTs() {
        return maTs;
    }

    public String getHoTen() {
        return hoTen;
    }

    public int getDiemUuTien() {
        return diemUuTien;
    }

    public int getDiemXetTuyen() {
        return diemXetTuyen;
    }

    public static String formatDiem(int x) {
        if (x % 10 == 0) {
            return String.valueOf(x / 10);
        }
        return String.format("%d.%d", x / 10, x % 10);
    }
}

public class Main {
    static int doiDiem(String s) {
        return (int) Math.round(Double.parseDouble(s.trim()) * 10);
    }

    static int diemUuTien(String maTs) {
        String kv = maTs.substring(0, 3);
        if (kv.equals("KV1")) {
            return 5;
        }
        if (kv.equals("KV2")) {
            return 10;
        }
        if (kv.equals("KV3")) {
            return 25;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<ThiSinh05059> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String maTs = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            int toan = doiDiem(sc.nextLine());
            int ly = doiDiem(sc.nextLine());
            int hoa = doiDiem(sc.nextLine());
            int uuTien = diemUuTien(maTs);
            int xetTuyen = 2 * toan + ly + hoa + uuTien;
            ds.add(new ThiSinh05059(maTs, hoTen, uuTien, xetTuyen));
        }
        int chiTieu = Integer.parseInt(sc.nextLine().trim());
        ds.sort(Comparator.comparingInt(ThiSinh05059::getDiemXetTuyen).reversed().thenComparing(ThiSinh05059::getMaTs));
        int diemChuan = ds.get(Math.min(chiTieu, n) - 1).getDiemXetTuyen();
        System.out.println(String.format("%d.%d", diemChuan / 10, diemChuan % 10));
        for (ThiSinh05059 ts : ds) {
            String trangThai;
            if (ts.getDiemXetTuyen() >= diemChuan) {
                trangThai = "TRUNG TUYEN";
            } else {
                trangThai = "TRUOT";
            }
            System.out.println(ts.getMaTs() + " " + ts.getHoTen() + " " + ThiSinh05059.formatDiem(ts.getDiemUuTien()) + " "
                    + ThiSinh05059.formatDiem(ts.getDiemXetTuyen()) + " " + trangThai);
        }
    }
}
