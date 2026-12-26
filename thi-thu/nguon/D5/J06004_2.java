import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class SinhVien {
    private String ma, ten, sdt;

    public SinhVien(String ma, String ten, String sdt) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
    }

    public String getMa() {
        return ma;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + sdt;
    }
}

class Nhom {
    private int stt;
    private String tenBaiTap;
    private ArrayList<SinhVien> thanhVien = new ArrayList<>();

    public Nhom(int stt) {
        this.stt = stt;
    }

    public void setTenBaiTap(String tenBaiTap) {
        this.tenBaiTap = tenBaiTap;
    }

    public void them(SinhVien sv) {
        thanhVien.add(sv);
    }

    public void in() {
        System.out.println("NHOM " + stt + ": " + tenBaiTap);
        thanhVien.sort(Comparator.comparing(SinhVien::getMa));
        for (SinhVien sv : thanhVien) System.out.println(sv);
        System.out.println("So thanh vien: " + thanhVien.size());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] a = sc.nextLine().trim().split("\\s+");
        int n = Integer.parseInt(a[0]);
        int m = Integer.parseInt(a[1]);

        // tao san M nhom rong, khoa la so thu tu nhom
        HashMap<Integer, Nhom> dsNhom = new HashMap<>();
        for (int i = 1; i <= m; i++) dsNhom.put(i, new Nhom(i));

        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String sdt = sc.nextLine().trim();
            int nhom = Integer.parseInt(sc.nextLine().trim());
            dsNhom.get(nhom).them(new SinhVien(ma, ten, sdt));
        }
        for (int i = 1; i <= m; i++) dsNhom.get(i).setTenBaiTap(sc.nextLine().trim());

        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            int x = Integer.parseInt(sc.nextLine().trim());
            if (dsNhom.containsKey(x)) dsNhom.get(x).in();
            else System.out.println("Khong co nhom " + x);
        }
    }
}
