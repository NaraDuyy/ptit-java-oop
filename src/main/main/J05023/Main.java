package J05023;

import java.util.ArrayList;
import java.util.Scanner;

class SinhVien05023 {
    private String maSinhVien;
    private String hoTen;
    private String lop;
    private String email;

    public SinhVien05023(String maSinhVien, String hoTen, String lop, String email) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getLop() {
        return lop;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s", maSinhVien, hoTen, lop, email);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien05023> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            ds.add(new SinhVien05023(ma, hoTen, lop, email));
        }
        int q = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < q; i++) {
            String khoa = sc.nextLine().trim();
            System.out.println("DANH SACH SINH VIEN KHOA " + khoa + ":");
            for (SinhVien05023 sv : ds) {
                if (sv.getLop().substring(1, 3).equals(khoa.substring(2))) {
                    System.out.println(sv);
                }
            }
        }
        sc.close();
    }
}
