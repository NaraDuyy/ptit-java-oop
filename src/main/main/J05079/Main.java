package J05079;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class LopHocPhan05079 {
    private String ma;
    private String ten;
    private String nhom;
    private String giangVien;

    public LopHocPhan05079(String ma, String ten, String nhom, String giangVien) {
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
        return String.format("%s %s %s", nhom, giangVien, ma);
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
        List<LopHocPhan05079> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = dong(sc);
            String ten = dong(sc);
            String nhom = dong(sc);
            String giangVien = dong(sc);
            danhSach.add(new LopHocPhan05079(ma, ten, nhom, giangVien));
        }
        int m = Integer.parseInt(dong(sc));
        for (int i = 0; i < m; i++) {
            String maMon = dong(sc);
            List<LopHocPhan05079> dsMon = new ArrayList<>();
            String tenMon = "";
            for (LopHocPhan05079 lhp : danhSach) {
                if (lhp.getMa().equals(maMon)) {
                    dsMon.add(lhp);
                    if (tenMon.isEmpty()) {
                        tenMon = lhp.getTen();
                    }
                }
            }
            dsMon.sort(Comparator.comparing(LopHocPhan05079::getNhom));
            System.out.println("Danh sach nhom lop mon " + tenMon + ":");
            for (LopHocPhan05079 lhp : dsMon) {
                System.out.println(lhp.getNhom() + " " + lhp.getGiangVien());
            }
        }
    }
}
