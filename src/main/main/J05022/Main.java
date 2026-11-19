package J05022;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class SinhVien05022 {
    private String ma;
    private String hoTen;
    private String lop;
    private String email;

    public SinhVien05022(String ma, String hoTen, String lop, String email) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
    }

    public String getLop() {
        return lop;
    }

    @Override
    public String toString() {
        return ma + " " + hoTen + " " + lop + " " + email;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<SinhVien05022> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            danhSach.add(new SinhVien05022(ma, hoTen, lop, email));
        }
        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String lop = sc.nextLine().trim();
            System.out.println("DANH SACH SINH VIEN LOP " + lop + ":");
            for (SinhVien05022 sv : danhSach) {
                if (sv.getLop().equals(lop)) {
                    System.out.println(sv);
                }
            }
        }
        sc.close();
    }
}
