import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;

class SinhVien {
    private String ma, ten, lop;
    private int diem = 0; // chua co du lieu diem danh thi coi nhu vang het, diem 0

    public SinhVien(String ma, String ten, String lop) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
    }

    public void tinhDiem(String diemDanh) {
        diem = 10;
        for (char c : diemDanh.toCharArray()) {
            if (c == 'v') diem -= 2;
            else if (c == 'm') diem -= 1;
        }
        if (diem < 0) diem = 0;
    }

    public String getMa() {
        return ma;
    }

    public String getLop() {
        return lop;
    }

    public int getDiem() {
        return diem;
    }

    @Override
    public String toString() {
        String s = ma + " " + ten + " " + lop + " " + diem;
        if (diem == 0) s += " KDDK";
        return s;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien> ds = new ArrayList<>();
        HashMap<String, SinhVien> theoMa = new HashMap<>(); // tra cuu nhanh theo ma
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            SinhVien sv = new SinhVien(ma, ten, lop);
            ds.add(sv);
            theoMa.put(ma, sv);
        }

        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            theoMa.get(a[0]).tinhDiem(a[1]);
        }

        ds.sort(Comparator.comparing(SinhVien::getDiem).reversed().thenComparing(SinhVien::getMa));

        TreeMap<String, Integer> siSo = new TreeMap<>(); // lop -> so sinh vien
        TreeMap<String, Integer> kddk = new TreeMap<>(); // lop -> so sinh vien KDDK
        for (SinhVien sv : ds) {
            System.out.println(sv);
            String lop = sv.getLop();
            siSo.put(lop, siSo.getOrDefault(lop, 0) + 1);
            if (sv.getDiem() == 0) kddk.put(lop, kddk.getOrDefault(lop, 0) + 1);
        }
        for (String lop : siSo.keySet()) {
            System.out.println("Lop " + lop + ": " + siSo.get(lop) + " sinh vien, " + kddk.getOrDefault(lop, 0) + " KDDK");
        }
    }
}
