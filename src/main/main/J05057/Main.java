package J05057;

import java.util.Scanner;

class ThiSinh05057 {
    private String ma;
    private String ten;
    private int uuTien;
    private int tongDiem;
    private int diemXetTuyen;

    public ThiSinh05057(String ma, String ten, int uuTien, int tongDiem) {
        this.ma = ma;
        this.ten = ten;
        this.uuTien = uuTien;
        this.tongDiem = tongDiem;
        this.diemXetTuyen = tongDiem + uuTien;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public int getUuTien() {
        return uuTien;
    }

    public int getTongDiem() {
        return tongDiem;
    }

    public int getDiemXetTuyen() {
        return diemXetTuyen;
    }

    public static String dinhDang(int x) {
        if (x % 10 == 0) {
            return String.valueOf(x / 10);
        }
        return (x / 10) + "." + (x % 10);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int DIEM_CHUAN = 240;
        int n = Integer.parseInt(sc.nextLine().trim());
        ThiSinh05057[] ds = new ThiSinh05057[n];
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            int toan = (int) Math.round(Double.parseDouble(sc.nextLine().trim()) * 10);
            int ly = (int) Math.round(Double.parseDouble(sc.nextLine().trim()) * 10);
            int hoa = (int) Math.round(Double.parseDouble(sc.nextLine().trim()) * 10);
            String khuVuc = ma.substring(0, 3);
            int uuTien;
            if (khuVuc.equals("KV1")) {
                uuTien = 5;
            } else if (khuVuc.equals("KV2")) {
                uuTien = 10;
            } else if (khuVuc.equals("KV3")) {
                uuTien = 25;
            } else {
                uuTien = 0;
            }
            ds[i] = new ThiSinh05057(ma, ten, uuTien, 2 * toan + ly + hoa);
        }
        for (ThiSinh05057 ts : ds) {
            String trangThai;
            if (ts.getDiemXetTuyen() >= DIEM_CHUAN) {
                trangThai = "TRUNG TUYEN";
            } else {
                trangThai = "TRUOT";
            }
            System.out.println(String.format("%s %s %s %s %s", ts.getMa(), ts.getTen(),
                    ThiSinh05057.dinhDang(ts.getUuTien()), ThiSinh05057.dinhDang(ts.getTongDiem()), trangThai));
        }
    }
}
