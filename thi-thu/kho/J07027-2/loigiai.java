import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class Nhom {
    private int stt;
    private String tenBaiTap;
    private ArrayList<SinhVien> thanhVien = new ArrayList<>();

    public Nhom(int stt, String tenBaiTap) {
        this.stt = stt;
        this.tenBaiTap = tenBaiTap;
    }

    public void them(SinhVien sv) {
        thanhVien.add(sv);
    }

    public int getStt() {
        return stt;
    }

    public String getTenBaiTap() {
        return tenBaiTap;
    }

    public int getSoThanhVien() {
        return thanhVien.size();
    }

    @Override
    public String toString() {
        // sinh vien duoc them theo ma tang dan nen nguoi dau tien la truong nhom
        return stt + " " + thanhVien.size() + " " + thanhVien.get(0).getTen();
    }
}

class SinhVien {
    private String ma, ten, sdt;
    private Nhom nhom;

    public SinhVien(String ma, String ten, String sdt) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
    }

    public void setNhom(Nhom nhom) {
        this.nhom = nhom;
    }

    public Nhom getNhom() {
        return nhom;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + sdt + " " + nhom.getStt() + " " + nhom.getTenBaiTap();
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        HashMap<String, SinhVien> dsSV = new HashMap<>();
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String sdt = sc.nextLine().trim();
            dsSV.put(ma, new SinhVien(ma, ten, sdt));
        }

        HashMap<Integer, Nhom> dsNhom = new HashMap<>();
        sc = new Scanner(new File("BAITAP.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 1; i <= m; i++) {
            dsNhom.put(i, new Nhom(i, sc.nextLine().trim()));
        }

        sc = new Scanner(new File("NHOM.in"));
        for (int i = 0; i < n; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            dsSV.get(a[0]).setNhom(dsNhom.get(Integer.parseInt(a[1])));
        }

        ArrayList<SinhVien> ds = new ArrayList<>(dsSV.values());
        ds.sort(Comparator.comparing(SinhVien::getMa));
        for (SinhVien sv : ds) {
            System.out.println(sv);
            sv.getNhom().them(sv);
        }

        System.out.println("THONG KE NHOM:");
        ArrayList<Nhom> nhoms = new ArrayList<>(dsNhom.values());
        nhoms.sort(Comparator.comparing(Nhom::getSoThanhVien).reversed().thenComparing(Nhom::getStt));
        for (Nhom x : nhoms) {
            if (x.getSoThanhVien() > 0) System.out.println(x);
        }
    }
}
