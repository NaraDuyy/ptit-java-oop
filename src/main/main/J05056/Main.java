package J05056;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

class VanDongVien05056 {
    private String ten;
    private int thucTe;
    private int uuTien;
    private int xetHang;
    private int xepHang;

    public VanDongVien05056(String ten, int thucTe, int uuTien) {
        this.ten = ten;
        this.thucTe = thucTe;
        this.uuTien = uuTien;
        this.xetHang = thucTe - uuTien;
    }

    public String getTen() {
        return ten;
    }

    public int getThucTe() {
        return thucTe;
    }

    public int getUuTien() {
        return uuTien;
    }

    public int getXetHang() {
        return xetHang;
    }

    public int getXepHang() {
        return xepHang;
    }

    public void setXepHang(int xepHang) {
        this.xepHang = xepHang;
    }

    public static int doiGiay(String hms) {
        String[] p = hms.split(":");
        return Integer.parseInt(p[0]) * 3600 + Integer.parseInt(p[1]) * 60 + Integer.parseInt(p[2]);
    }

    public static String dinhDang(int giay) {
        return String.format("%02d:%02d:%02d", giay / 3600, (giay % 3600) / 60, giay % 60);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NAM_HIEN_TAI = 2021;
        int n = Integer.parseInt(sc.nextLine().trim());
        VanDongVien05056[] ds = new VanDongVien05056[n];
        for (int i = 0; i < n; i++) {
            String ten = sc.nextLine().trim();
            String ngaySinh = sc.nextLine().trim();
            String xuatPhat = sc.nextLine().trim();
            String denDich = sc.nextLine().trim();
            int namSinh = Integer.parseInt(ngaySinh.substring(ngaySinh.lastIndexOf('/') + 1));
            int tuoi = NAM_HIEN_TAI - namSinh;
            int uuTien;
            if (tuoi < 18) {
                uuTien = 0;
            } else if (tuoi < 25) {
                uuTien = 1;
            } else if (tuoi < 32) {
                uuTien = 2;
            } else {
                uuTien = 3;
            }
            int thucTe = VanDongVien05056.doiGiay(denDich) - VanDongVien05056.doiGiay(xuatPhat);
            ds[i] = new VanDongVien05056(ten, thucTe, uuTien);
        }
        VanDongVien05056[] sapXep = ds.clone();
        Arrays.sort(sapXep, Comparator.comparingInt(VanDongVien05056::getXetHang));
        for (int i = 0; i < n; i++) {
            int hang = 1;
            for (int j = 0; j < n; j++) {
                if (ds[j].getXetHang() < ds[i].getXetHang()) {
                    hang++;
                }
            }
            ds[i].setXepHang(hang);
        }
        for (int i = 0; i < n; i++) {
            VanDongVien05056 vd = sapXep[i];
            int stt = Arrays.asList(ds).indexOf(vd) + 1;
            System.out.println(String.format("VDV%02d %s %s %s %s %d", stt, vd.getTen(),
                    VanDongVien05056.dinhDang(vd.getThucTe()),
                    VanDongVien05056.dinhDang(vd.getUuTien()),
                    VanDongVien05056.dinhDang(vd.getXetHang()), vd.getXepHang()));
        }
    }
}
