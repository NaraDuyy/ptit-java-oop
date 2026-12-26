import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class MonHoc {
    private String ma, ten;
    private boolean coNguoiDay = false;

    public MonHoc(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }

    public String getMa() {
        return ma;
    }

    public void phanCong() {
        coNguoiDay = true;
    }

    public boolean isCoNguoiDay() {
        return coNguoiDay;
    }

    @Override
    public String toString() {
        return ma + " " + ten;
    }
}

class GiangVien {
    private String ma, ten;
    private double tongGio = 0;

    public GiangVien(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }

    public void congGio(double gio) {
        tongGio += gio;
    }

    public String getMa() {
        return ma;
    }

    public double getTongGio() {
        return tongGio;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + String.format("%.2f", tongGio);
    }
}

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        // ArrayList giu thu tu nhap, HashMap de tim nhanh theo ma
        ArrayList<MonHoc> dsMon = new ArrayList<>();
        HashMap<String, MonHoc> timMon = new HashMap<>();
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int m = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < m; i++) {
            String[] a = sc.nextLine().trim().split("\\s+", 2);
            MonHoc mon = new MonHoc(a[0], a[1]);
            dsMon.add(mon);
            timMon.put(a[0], mon);
        }

        HashMap<String, GiangVien> timGV = new HashMap<>();
        sc = new Scanner(new File("GIANGVIEN.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] a = sc.nextLine().trim().split("\\s+", 2);
            timGV.put(a[0], new GiangVien(a[0], a[1]));
        }

        sc = new Scanner(new File("GIOCHUAN.in"));
        int k = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < k; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");
            timGV.get(a[0]).congGio(Double.parseDouble(a[2]));
            timMon.get(a[1]).phanCong();
        }

        ArrayList<GiangVien> dsGV = new ArrayList<>(timGV.values());
        dsGV.sort(Comparator.comparing(GiangVien::getTongGio).reversed().thenComparing(GiangVien::getMa));
        for (GiangVien gv : dsGV) System.out.println(gv);

        System.out.println("MON CHUA PHAN CONG:");
        int dem = 0;
        for (MonHoc mon : dsMon) {
            if (!mon.isCoNguoiDay()) {
                System.out.println(mon);
                dem++;
            }
        }
        if (dem == 0) System.out.println("Khong co");
    }
}
