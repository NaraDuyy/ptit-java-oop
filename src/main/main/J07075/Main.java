package J07075;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner monSc = new Scanner(new File("MONHOC.in"));
        int soMon = Integer.parseInt(monSc.nextLine().trim());
        List<MonHoc> dsMon = new ArrayList<>();
        for (int i = 0; i < soMon; i++) {
            String ma = monSc.nextLine().trim();
            String ten = monSc.nextLine().trim();
            int tinChi = Integer.parseInt(monSc.nextLine().trim());
            dsMon.add(new MonHoc(ma, ten, tinChi));
        }
        monSc.close();

        Scanner lichSc = new Scanner(new File("LICHGD.in"));
        int soNhom = Integer.parseInt(lichSc.nextLine().trim());
        List<NhomLop> dsNhom = new ArrayList<>();
        for (int i = 1; i <= soNhom; i++) {
            String maMon = lichSc.nextLine().trim();
            int thu = Integer.parseInt(lichSc.nextLine().trim());
            int kip = Integer.parseInt(lichSc.nextLine().trim());
            String giangVien = lichSc.nextLine().trim();
            String phong = lichSc.nextLine().trim();
            dsNhom.add(new NhomLop(String.format("HP%03d", i), maMon, thu, kip, giangVien, phong));
        }
        String giangVienCanLietKe = lichSc.nextLine().trim();
        lichSc.close();

        System.out.println("LICH GIANG DAY GIANG VIEN " + giangVienCanLietKe + ":");
        dsNhom.stream()
                .filter(g -> g.getGiangVien().equals(giangVienCanLietKe))
                .sorted(Comparator.comparingInt(NhomLop::getThu)
                        .thenComparingInt(NhomLop::getKip)
                        .thenComparing(NhomLop::getGiangVien))
                .forEach(g -> System.out.println(g.getMa() + " " + tenMon(dsMon, g.getMaMon()) + " "
                        + g.getThu() + " " + g.getKip() + " " + g.getPhong()));
    }

    private static String tenMon(List<MonHoc> ds, String ma) {
        for (MonHoc m : ds) {
            if (m.getMa().equals(ma)) {
                return m.getTen();
            }
        }
        return "";
    }
}

class MonHoc {
    private final String ma;
    private final String ten;
    private final int tinChi;

    public MonHoc(String ma, String ten, int tinChi) {
        this.ma = ma;
        this.ten = ten;
        this.tinChi = tinChi;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public int getTinChi() {
        return tinChi;
    }
}

class NhomLop {
    private final String ma;
    private final String maMon;
    private final int thu;
    private final int kip;
    private final String giangVien;
    private final String phong;

    public NhomLop(String ma, String maMon, int thu, int kip, String giangVien, String phong) {
        this.ma = ma;
        this.maMon = maMon;
        this.thu = thu;
        this.kip = kip;
        this.giangVien = giangVien;
        this.phong = phong;
    }

    public String getMa() {
        return ma;
    }

    public String getMaMon() {
        return maMon;
    }

    public int getThu() {
        return thu;
    }

    public int getKip() {
        return kip;
    }

    public String getGiangVien() {
        return giangVien;
    }

    public String getPhong() {
        return phong;
    }
}
