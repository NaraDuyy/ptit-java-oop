package J05080;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class LopHocPhan05080 {
    private String ma;
    private String ten;
    private String nhom;
    private String giangVien;

    public LopHocPhan05080(String ma, String ten, String nhom, String giangVien) {
        this.ma = ma;
        this.ten = ten;
        this.nhom = nhom;
        this.giangVien = giangVien;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getNhom() {
        return nhom;
    }

    public String getGiangVien() {
        return giangVien;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", ma, ten, nhom);
    }
}

public class Main {
    private static String dong(Scanner sc) {
        String s;
        do {
            s = sc.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(dong(sc));
        List<LopHocPhan05080> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = dong(sc);
            String ten = dong(sc);
            String nhom = dong(sc);
            String giangVien = dong(sc);
            danhSach.add(new LopHocPhan05080(ma, ten, nhom, giangVien));
        }
        int m = Integer.parseInt(dong(sc));
        for (int i = 0; i < m; i++) {
            String tenGv = dong(sc);
            List<LopHocPhan05080> dsGv = new ArrayList<>();
            for (LopHocPhan05080 lhp : danhSach) {
                if (lhp.getGiangVien().equals(tenGv)) {
                    dsGv.add(lhp);
                }
            }
            dsGv.sort(Comparator.comparing(LopHocPhan05080::getMa).thenComparing(LopHocPhan05080::getNhom));
            System.out.println("Danh sach cho giang vien " + tenGv + ":");
            for (LopHocPhan05080 lhp : dsGv) {
                System.out.println(lhp);
            }
        }
    }
}
