package J05020;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class SinhVien05020 {
    private String ma;
    private String hoTen;
    private String lop;
    private String email;

    public SinhVien05020(String ma, String hoTen, String lop, String email) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
    }

    public String getMa() {
        return ma;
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
        List<SinhVien05020> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String hoTen = sc.nextLine().trim();
            String lop = sc.nextLine().trim();
            String email = sc.nextLine().trim();
            danhSach.add(new SinhVien05020(ma, hoTen, lop, email));
        }
        danhSach.sort(Comparator.comparing(SinhVien05020::getLop).thenComparing(SinhVien05020::getMa));
        for (SinhVien05020 sv : danhSach) {
            System.out.println(sv);
        }
        sc.close();
    }
}
