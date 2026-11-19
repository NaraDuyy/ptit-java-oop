package J07060;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner monSc = new Scanner(new File("MONTHI.in"));
        int nMon = Integer.parseInt(monSc.nextLine().trim());
        Map<String, MonThi> dsMon = new HashMap<>();
        for (int i = 0; i < nMon; i++) {
            String ma = monSc.nextLine().trim();
            String ten = monSc.nextLine().trim();
            String hinhThuc = monSc.nextLine().trim();
            dsMon.put(ma, new MonThi(ma, ten, hinhThuc));
        }
        monSc.close();

        Scanner caSc = new Scanner(new File("CATHI.in"));
        int nCa = Integer.parseInt(caSc.nextLine().trim());
        Map<String, CaThi> dsCa = new HashMap<>();
        for (int i = 1; i <= nCa; i++) {
            String ngay = caSc.nextLine().trim();
            String gio = caSc.nextLine().trim();
            String phong = caSc.nextLine().trim();
            CaThi ca = new CaThi(i, ngay, gio, phong);
            dsCa.put(ca.getMa(), ca);
        }
        caSc.close();

        Scanner lichSc = new Scanner(new File("LICHTHI.in"));
        int nLich = Integer.parseInt(lichSc.nextLine().trim());
        List<LichThi> ds = new ArrayList<>();
        for (int i = 0; i < nLich; i++) {
            String[] p = lichSc.nextLine().trim().split("\\s+");
            ds.add(new LichThi(dsCa.get(p[0]), dsMon.get(p[1]), p[2], Integer.parseInt(p[3])));
        }
        lichSc.close();

        ds.sort(Comparator.comparing(LichThi::getThoiGianCa).thenComparing(LichThi::getMaCa));
        for (LichThi lt : ds) {
            System.out.println(lt);
        }
    }
}

class MonThi {
    private String ma;
    private String ten;
    private String hinhThuc;

    public MonThi(String ma, String ten, String hinhThuc) {
        this.ma = ma;
        this.ten = ten;
        this.hinhThuc = hinhThuc;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getHinhThuc() {
        return hinhThuc;
    }
}

class CaThi {
    private String ma;
    private String ngay;
    private String gio;
    private String phong;
    private LocalDateTime thoiGian;

    public CaThi(int stt, String ngay, String gio, String phong) {
        this.ma = String.format("C%03d", stt);
        this.ngay = ngay;
        this.gio = gio;
        this.phong = phong;
        this.thoiGian = LocalDateTime.parse(ngay + " " + gio, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public String getMa() {
        return ma;
    }

    public String getNgay() {
        return ngay;
    }

    public String getGio() {
        return gio;
    }

    public String getPhong() {
        return phong;
    }

    public LocalDateTime getThoiGian() {
        return thoiGian;
    }
}

class LichThi {
    private CaThi ca;
    private MonThi mon;
    private String nhom;
    private int soSinhVien;

    public LichThi(CaThi ca, MonThi mon, String nhom, int soSinhVien) {
        this.ca = ca;
        this.mon = mon;
        this.nhom = nhom;
        this.soSinhVien = soSinhVien;
    }

    public LocalDateTime getThoiGianCa() {
        return ca.getThoiGian();
    }

    public String getMaCa() {
        return ca.getMa();
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %s %d", ca.getNgay(), ca.getGio(), ca.getPhong(), mon.getTen(), nhom, soSinhVien);
    }
}
